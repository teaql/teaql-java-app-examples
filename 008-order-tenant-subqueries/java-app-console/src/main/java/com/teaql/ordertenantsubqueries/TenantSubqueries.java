package com.teaql.ordertenantsubqueries;

import com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform;
import com.teaql.ordertenantsubqueries.customerorder.CustomerOrder;
import com.teaql.ordertenantsubqueries.lineinspection.LineInspection;
import com.teaql.ordertenantsubqueries.orderline.OrderLine;
import com.teaql.ordertenantsubqueries.orderline.OrderLineRequest;
import io.teaql.core.CompiledRowMapper;
import io.teaql.core.Entity;
import io.teaql.core.UserContext;
import io.teaql.provider.jdbc.JdbcSqlExecutor;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import javax.sql.DataSource;

final class TenantSubqueries {
    private static final String ORDER = "PO-42";
    private static final String SEED = "Prepare synthetic procurement fixture";
    private static final String PURPOSE = "Show only inspection matches within the buyer's tenant";

    record Tenant(CommercePlatform platform) {
        long id() { return platform.getId(); }
    }

    record Evidence(long orderId, List<Long> lineIds, List<Long> inspectionIds, long count, boolean exists) {}

    static void verify(UserContext context, RecordingExecutor executor) {
        var a = new Tenant(tenant(context, "Cedar", "TENANT-A"));
        var b = new Tenant(tenant(context, "Harbor", "TENANT-B"));
        var aOrder = order(context, a);
        var bOrder = order(context, b);
        var aLine = line(context, aOrder, a, "PAPER-01");
        var foreignLine = line(context, aOrder, b, "FOREIGN-01");
        var bLine = line(context, bOrder, b, "BOX-01");
        var aInspection = inspection(context, aLine, a, "CLEARED");
        inspection(context, aLine, b, "HOLD");
        inspection(context, foreignLine, b, "HOLD");
        var bInspection = inspection(context, bLine, b, "HOLD");

        // These sessions are selected on the server; the request only supplies a result code.
        var sessions = Map.of("cedar-fixture", a, "harbor-fixture", b);
        executor.recording = true;
        denied(() -> inspect(context, sessions, "unknown", Map.of("result", "HOLD")));
        denied(() -> inspect(context, sessions, "cedar-fixture", Map.of("result", "HOLD", "tenant", "TENANT-B")));
        denied(() -> inspect(context, Map.of(), "cedar-fixture", Map.of("result", "HOLD")));
        require(executor.selects == 0, "Rejected requests must execute no SQL");

        var negative = inspect(context, sessions, "cedar-fixture", Map.of("result", "HOLD"));
        var positive = inspect(context, sessions, "cedar-fixture", Map.of("result", "CLEARED"));
        var harbor = inspect(context, sessions, "harbor-fixture", Map.of("result", "HOLD"));
        require(negative.equals(new Evidence(aOrder.getId(), List.of(), List.of(), 0, false)), "Cedar HOLD leaked a Harbor match");
        require(positive.equals(new Evidence(aOrder.getId(), List.of(aLine.getId()), List.of(aInspection.getId()), 1, true)), "Cedar CLEARED control failed");
        require(harbor.equals(new Evidence(bOrder.getId(), List.of(bLine.getId()), List.of(bInspection.getId()), 1, true)), "Harbor HOLD control failed");

        // Remove one application filter in the disposable fixture only. This checks the
        // negative assertion detects a foreign inspection linked to a Cedar-owned line.
        var boundaryControl = query(context, a, "HOLD", false);
        require(boundaryControl.count() == 1 && boundaryControl.exists(), "The fixture must detect a missed inspection filter");
        require(executor.selects > 0, "Expected SQL from the provider");
        System.out.println("cedar HOLD    " + negative);
        System.out.println("cedar CLEARED " + positive);
        System.out.println("harbor HOLD   " + harbor);
        System.out.println("fixture control detected a missed inspection filter");
        System.out.println("PASS trusted-session, nested rows, relation count, and existence");
    }

    private static Evidence inspect(UserContext context, Map<String, Tenant> sessions, String session,
                                    Map<String, String> request) {
        Tenant tenant = sessions.get(session);
        if (tenant == null || !request.keySet().equals(java.util.Set.of("result"))) {
            throw new IllegalArgumentException("No trusted tenant or unexpected input fields");
        }
        return query(context, tenant, request.get("result"), true);
    }

    private static Evidence query(UserContext context, Tenant tenant, String code, boolean scopeInspection) {
        var selectedInspections = Q.lineInspections().withResultCodeIs(code).unlimited();
        if (scopeInspection) selectedInspections.filterByCommercePlatform(tenant.id());
        OrderLineRequest lines = Q.orderLines().filterByCommercePlatform(tenant.id())
                .withLineInspectionListMatching(selectedInspections).unlimited();
        var nestedLines = Q.orderLines().filterByCommercePlatform(tenant.id())
                .withLineInspectionListMatching(selectedInspections)
                .selectLineInspectionListWith(selectedInspections);
        CustomerOrder order = Q.customerOrders().filterByCommercePlatform(tenant.id()).withOrderNumberIs(ORDER)
                .selectOrderLineListWith(nestedLines)
                .countOrderLinesWith("matching_lines", lines)
                .comment("Load the scoped order, matching lines, and inspections").purpose(PURPOSE)
                .executeForOne(context);
        require(order != null, "The authorized order must exist");
        boolean exists = !Q.customerOrders().filterByCommercePlatform(tenant.id()).withOrderNumberIs(ORDER)
                .withOrderLineListMatching(lines).limit(1)
                .comment("Check whether the order has matching lines").purpose(PURPOSE)
                .executeForList(context).isEmpty();
        var visibleLines = order.getOrderLineList();
        return new Evidence(order.getId(), visibleLines.stream().map(line -> line.getId()).toList(),
                visibleLines.stream().flatMap(line -> line.getLineInspectionList().stream())
                        .map(inspection -> inspection.getId()).toList(),
                ((Number) order.getDynamicProperty("matching_lines")).longValue(), exists);
    }

    private static CommercePlatform tenant(UserContext context, String name, String key) {
        var platform = Q.commercePlatforms().comment("Create tenant").purpose(SEED).newEntity(context);
        platform.updateName(name);
        platform.updateTenantKey(key);
        return platform.auditAs(SEED).save(context);
    }

    private static CustomerOrder order(UserContext context, Tenant tenant) {
        var order = Q.customerOrders().comment("Create purchase order").purpose(SEED).newEntity(context);
        order.updateOrderNumber(ORDER);
        order.updateCommercePlatform(tenant.platform());
        return order.auditAs(SEED).save(context);
    }

    private static OrderLine line(UserContext context, CustomerOrder order, Tenant tenant, String sku) {
        var line = Q.orderLines().comment("Create order line").purpose(SEED).newEntity(context);
        line.updateCustomerOrder(order);
        line.updateCommercePlatform(tenant.platform());
        line.updateSku(sku);
        return line.auditAs(SEED).save(context);
    }

    private static LineInspection inspection(UserContext context, OrderLine line, Tenant tenant, String code) {
        var inspection = Q.lineInspections().comment("Create line inspection").purpose(SEED).newEntity(context);
        inspection.updateOrderLine(line);
        inspection.updateCommercePlatform(tenant.platform());
        inspection.updateResultCode(code);
        return inspection.auditAs(SEED).save(context);
    }

    private static void denied(Runnable query) {
        try {
            query.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError("Expected boundary denial");
    }

    private static void require(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    static final class RecordingExecutor extends JdbcSqlExecutor {
        private boolean recording;
        private int selects;

        RecordingExecutor(DataSource source) {
            super(source);
        }

        @Override
        public List<Map<String, Object>> queryForList(String sql, Object[] parameters) {
            var result = super.queryForList(sql, parameters);
            record(sql, parameters);
            return result;
        }

        @Override
        public <T extends Entity> List<T> query(String sql, Object[] parameters, CompiledRowMapper<T> mapper) {
            var result = super.query(sql, parameters, mapper);
            record(sql, parameters);
            return result;
        }

        private void record(String sql, Object[] parameters) {
            if (recording) {
                selects++;
                System.out.println("SQL " + sql.replaceAll("\\s+", " ").trim()
                        + " bind=" + Arrays.toString(parameters));
            }
        }
    }
}
