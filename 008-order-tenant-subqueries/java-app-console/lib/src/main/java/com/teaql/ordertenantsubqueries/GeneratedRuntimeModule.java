package com.teaql.ordertenantsubqueries;

/** Passive generated manifest. Database changes require context.ensureSchema(). */
public final class GeneratedRuntimeModule {
  private static final io.teaql.core.RuntimeModule MODULE = io.teaql.core.RuntimeModule.of(new EntityMetaRegistry())
      .withCheckers(new com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatformChecker(), new com.teaql.ordertenantsubqueries.customerorder.CustomerOrderChecker(), new com.teaql.ordertenantsubqueries.orderline.OrderLineChecker(), new com.teaql.ordertenantsubqueries.lineinspection.LineInspectionChecker())
      .withCheckerPresentation(io.teaql.core.checker.CheckerPresentation.Model.fromJson(String.join("", "{\"schema\":\"teaql.checker-model/v1\",\"revision\":\"sha256:d63e3a4ea25f19c5efb7ef649320476fbb1538e83669e4aade4773a669d24204\",\"entities\":{\"CommercePlatform\":{\"labels\":{\"en\":\"commerce platform\"},\"fields\":[{\"name\":\"customer_order_list\",\"targetType\":\"CustomerOrder\",\"labels\":{\"en\":\"customer order\"},\"aliases\":[\"CustomerOrderList\",\"customerOrderList\"]},{\"name\":\"id\",\"labels\":{\"en\":\"id\"},\"aliases\":[\"Id\"]},{\"name\":\"line_inspection_list\",\"targetType\":\"LineInspection\",\"labels\":{\"en\":\"line inspection\"},\"aliases\":[\"LineInspectionList\",\"lineInspectionList\"]},{\"name\":\"name\",\"labels\":{\"en\":\"name\"},\"aliases\":[\"Name\"]},{\"name\":\"order_line_list\",\"targetType\":\"OrderLine\",\"labels\":{\"en\":\"order line\"},\"aliases\":[\"OrderLineList\",\"orderLineList\"]},{\"name\":\"tenant_key\",\"labels\":{\"en\":\"tenant key\"},\"aliases\":[\"TenantKey\",\"tenantKey\"]},{\"name\":\"version\",\"labels\":{\"en\":\"version\"},\"aliases\":[\"Version\"]}]},\"CustomerOrder\":{\"labels\":{\"en\":\"customer order\"},\"fields\":[{\"name\":\"commerce_platform\",\"targetType\":\"CommercePlatform\",\"labels\":{\"en\":\"commerce platform\"},\"aliases\":[\"CommercePlatform\",\"commercePlatform\"]},{\"name\":\"id\",\"labels\":{\"en\":\"id\"},\"aliases\":[\"Id\"]},{\"name\":\"order_line_list\",\"targetType\":\"OrderLine\",\"labels\":{\"en\":\"order line\"},\"aliases\":[\"OrderLineList\",\"orderLineList\"]},{\"name\":\"order_number\",\"labels\":{\"en\":\"order number\"},\"aliases\":[\"OrderNumber\",\"orderNumber\"]},{\"name\":\"version\",\"labels\":{\"en\":\"version\"},\"aliases\":[\"Version\"]}]},\"LineInspection\":{\"labels\":{\"en\":\"line inspection\"},\"fields\":[{\"name\":\"commerce_platform\",\"targetType\":\"CommercePlatform\",\"labels\":{\"en\":\"commerce platform\"},\"aliases\":[\"CommercePlatform\",\"commercePlatform\"]},{\"name\":\"id\",\"labels\":{\"en\":\"id\"},\"aliases\":[\"Id\"]},{\"name\":\"order_line\",\"targetType\":\"OrderLine\",\"labels\":{\"en\":\"order line\"},\"aliases\":[\"OrderLine\",\"orderLine\"]},{\"name\":\"result_code\",\"labels\":{\"en\":\"result code\"},\"aliases\":[\"ResultCode\",\"resultCode\"]},{\"name\":\"version\",\"labels\":{\"en\":\"version\"},\"aliases\":[\"Version\"]}]},\"OrderLine\":{\"labels\":{\"en\":\"order line\"},\"fields\":[{\"name\":\"commerce_platform\",\"targetType\":\"CommercePlatform\",\"labels\":{\"en\":\"commerce platform\"},\"aliases\":[\"CommercePlatform\",\"commercePlatform\"]},{\"name\":\"customer_order\",\"targetType\":\"CustomerOrder\",\"labels\":{\"en\":\"customer order\"},\"aliases\":[\"CustomerOrder\",\"customerOrder\"]},{\"name\":\"id\",\"labels\":{\"en\":\"id\"},\"aliases\":[\"Id\"]},{\"name\":\"line_inspection_list\",\"targetType\":\"LineInspection\",\"labels\":{\"en\":\"line inspection\"},\"aliases\":[\"LineInspectionList\",\"lineInspectionList\"]},{\"name\":\"sku\",\"labels\":{\"en\":\"sku\"},\"aliases\":[\"Sku\"]},{\"name\":\"version\",\"labels\":{\"en\":\"version\"},\"aliases\":[\"Version\"]}]}}}")))
      .withBootstrap(GeneratedRuntimeModule::ensureGeneratedBootstrap);

  private GeneratedRuntimeModule() {}
  public static io.teaql.core.RuntimeModule module() { return MODULE; }

  /** Canonical KSML field to selected JSON wire name, consumed by HTTP/TFP adapters. */
  public static java.util.Map<String, java.util.Map<String, String>> wireFieldMappings() {
    return java.util.Map.ofEntries(
        java.util.Map.entry("CommercePlatform", java.util.Map.ofEntries(java.util.Map.entry("id", "id"), java.util.Map.entry("name", "name"), java.util.Map.entry("tenant_key", "tenantKey"), java.util.Map.entry("version", "version"))),
        java.util.Map.entry("CustomerOrder", java.util.Map.ofEntries(java.util.Map.entry("id", "id"), java.util.Map.entry("order_number", "orderNumber"), java.util.Map.entry("commerce_platform", "commercePlatform"), java.util.Map.entry("version", "version"))),
        java.util.Map.entry("OrderLine", java.util.Map.ofEntries(java.util.Map.entry("id", "id"), java.util.Map.entry("sku", "sku"), java.util.Map.entry("customer_order", "customerOrder"), java.util.Map.entry("commerce_platform", "commercePlatform"), java.util.Map.entry("version", "version"))),
        java.util.Map.entry("LineInspection", java.util.Map.ofEntries(java.util.Map.entry("id", "id"), java.util.Map.entry("result_code", "resultCode"), java.util.Map.entry("order_line", "orderLine"), java.util.Map.entry("commerce_platform", "commercePlatform"), java.util.Map.entry("version", "version")))
    );
  }

  /** Accepted legacy aliases; empty until explicitly declared by the model. */
  public static java.util.Map<String, java.util.Map<String, String>> wireFieldAliases() {
    return java.util.Map.of();
  }

  private static void ensureGeneratedBootstrap(io.teaql.core.UserContext context) {
    var domainRoots = Q.commercePlatforms().withIdIs(1L).comment("what: locate generated Domain Root").purpose("why: idempotent runtime bootstrap").executeForList(context);
    com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform domainRoot;
    if (domainRoots.isEmpty()) {
      domainRoot = new com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform();
      io.teaql.core.GeneratedSchemaBootstrap.initializeFixedId(context, domainRoot, 1L);
      domainRoot.updateName("Cedar");
      domainRoot.updateTenantKey("TENANT-A");
      domainRoot.auditAs("create generated Domain Root CommercePlatform").save(context);
    } else { domainRoot = domainRoots.get(0); }
    context.withActiveRoot(new io.teaql.core.ContextEntityRef("CommercePlatform", domainRoot.getId()));
  }
}
