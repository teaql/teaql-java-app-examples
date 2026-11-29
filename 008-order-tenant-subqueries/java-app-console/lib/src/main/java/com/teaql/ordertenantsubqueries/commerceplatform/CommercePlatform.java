
package com.teaql.ordertenantsubqueries.commerceplatform;

import com.teaql.ordertenantsubqueries.customerorder.CustomerOrder;
import com.teaql.ordertenantsubqueries.lineinspection.LineInspection;
import com.teaql.ordertenantsubqueries.orderline.OrderLine;
import io.teaql.core.Audited;
import io.teaql.core.BaseEntity;
import io.teaql.core.EntityStatus;
import io.teaql.core.FieldLayout;
import io.teaql.core.FrameworkInternal;
import io.teaql.core.RemoteInput;
import io.teaql.core.SmartList;
import io.teaql.core.checker.JsonFieldNamingProfile;
import java.util.Objects;

/**
 * [TEAQL AI WARNING]
 * TeaQL was explicitly designed to PREVENT AI hallucinations and random guessing.
 * DO NOT GUESS METHOD NAMES!
 * The methods listed below are the ONLY valid ways to interact with this entity.
 * If you encounter compilation errors (e.g., method not found), DO NOT guess another method name.
 * Read the method signatures in this file before proceeding.
 */
public class CommercePlatform extends BaseEntity implements RemoteInput {
    public static String INTERNAL_TYPE = "CommercePlatform";

    // Framework metadata: complete fixed layout, independent of SQL/projection order.
    public static final String __TEAQL_FIELD_LAYOUT_REVISION = "5e0f70a635730ec4b08ceefddaaae1fbe98e718647386dc0313f4c0b21d83bc6";
    public static final java.util.Map<String, Integer> __TEAQL_FIXED_FIELD_INDEXES =
        java.util.Map.ofEntries(java.util.Map.entry("id", 0), java.util.Map.entry("name", 1), java.util.Map.entry("tenant_key", 2), java.util.Map.entry("version", 3));
    public static final java.util.Map<String, java.util.List<String>> __TEAQL_FIXED_FIELD_MAPPINGS =
        java.util.Map.ofEntries(java.util.Map.entry("id", java.util.List.of("id", "id")), java.util.Map.entry("name", java.util.List.of("name", "name")), java.util.Map.entry("tenant_key", java.util.List.of("tenantKey", "tenant_key")), java.util.Map.entry("version", java.util.List.of("version", "version")));
    public static final java.util.Set<String> __TEAQL_FIXED_RELATION_NAMES = java.util.Set.of(
        "customer_order_list", "order_line_list", "line_inspection_list");
    public static final FieldLayout __TEAQL_FIELD_LAYOUT =
        FieldLayout.installGenerated(FieldLayout.generated(
            CommercePlatform.class, __TEAQL_FIELD_LAYOUT_REVISION,
            __TEAQL_FIXED_FIELD_INDEXES, __TEAQL_FIXED_FIELD_MAPPINGS, __TEAQL_FIXED_RELATION_NAMES,
            JsonFieldNamingProfile.fromModelValue("camelCase")));


    public static final String NAME_PROPERTY = "name";
    public static final String TENANT_KEY_PROPERTY = "tenant_key";
    public static final String CUSTOMER_ORDER_LIST_PROPERTY = "customer_order_list";
    public static final String ORDER_LINE_LIST_PROPERTY = "order_line_list";
    public static final String LINE_INSPECTION_LIST_PROPERTY = "line_inspection_list";
    private String name;

    private String tenantKey;

    private SmartList<CustomerOrder> customerOrderList;
    private SmartList<OrderLine> orderLineList;
    private SmartList<LineInspection> lineInspectionList;

    public String getName(){
        return this.name;
    }

    public String getTenantKey(){
        return this.tenantKey;
    }

    public SmartList<CustomerOrder> getCustomerOrderList(){
        return this.customerOrderList == null ? SmartList.unloaded() : this.customerOrderList;
    }
    public SmartList<OrderLine> getOrderLineList(){
        return this.orderLineList == null ? SmartList.unloaded() : this.orderLineList;
    }
    public SmartList<LineInspection> getLineInspectionList(){
        return this.lineInspectionList == null ? SmartList.unloaded() : this.lineInspectionList;
    }
    public CommercePlatform updateName(String name){
        name = (name == null ? null : name.trim());
        if(isPropertyLoaded(NAME_PROPERTY) && Objects.equals(this.name, name)){
            return this;
        }
        handleUpdate(NAME_PROPERTY, getName(), name);
        this.name = name;
        return this;
    }

    public CommercePlatform updateTenantKey(String tenantKey){
        tenantKey = (tenantKey == null ? null : tenantKey.trim());
        if(isPropertyLoaded(TENANT_KEY_PROPERTY) && Objects.equals(this.tenantKey, tenantKey)){
            return this;
        }
        handleUpdate(TENANT_KEY_PROPERTY, getTenantKey(), tenantKey);
        this.tenantKey = tenantKey;
        return this;
    }

    public CommercePlatform addCustomerOrder(CustomerOrder customerOrder){
        if (customerOrder == null){
            return this;
        }

        if(null == this.customerOrderList){
            SmartList<CustomerOrder> teaqlUnloadedItems = SmartList.unloaded();
            this.customerOrderList = teaqlUnloadedItems.map(value -> value);
        }

        this.customerOrderList.add(customerOrder);
        customerOrder.updateCommercePlatform(this);
        return this;
    }
    public CommercePlatform addOrderLine(OrderLine orderLine){
        if (orderLine == null){
            return this;
        }

        if(null == this.orderLineList){
            SmartList<OrderLine> teaqlUnloadedItems = SmartList.unloaded();
            this.orderLineList = teaqlUnloadedItems.map(value -> value);
        }

        this.orderLineList.add(orderLine);
        orderLine.updateCommercePlatform(this);
        return this;
    }
    public CommercePlatform addLineInspection(LineInspection lineInspection){
        if (lineInspection == null){
            return this;
        }

        if(null == this.lineInspectionList){
            SmartList<LineInspection> teaqlUnloadedItems = SmartList.unloaded();
            this.lineInspectionList = teaqlUnloadedItems.map(value -> value);
        }

        this.lineInspectionList.add(lineInspection);
        lineInspection.updateCommercePlatform(this);
        return this;
    }

    public static CommercePlatform refer(Long id){
        CommercePlatform refer = new CommercePlatform();
        refer.__internalSet("id", id);
        refer.set$status(EntityStatus.REFER);
        return refer;
    }
    @Override
    public String typeName(){
        return INTERNAL_TYPE;
    }

    public CommercePlatform comment(String comment){
        this.setComment(comment);
        return this;
    }

    @Override
    @SuppressWarnings("unchecked")
    public Audited<CommercePlatform> auditAs(String action) {
        return new Audited<>(this, action);
    }

    // ===== Framework Internal: generated switch dispatch =====
    @Override
    @FrameworkInternal
    public void __internalSet(String property, Object value) {
        markPropertyLoaded(property);
        switch (property) {
            case NAME_PROPERTY: this.name = (value == null ? null : ((String)value).trim()); break;

            case TENANT_KEY_PROPERTY: this.tenantKey = (value == null ? null : ((String)value).trim()); break;

            case "customer_order_list": this.customerOrderList = (SmartList<CustomerOrder>) value; break;
            case "order_line_list": this.orderLineList = (SmartList<OrderLine>) value; break;
            case "line_inspection_list": this.lineInspectionList = (SmartList<LineInspection>) value; break;
            default: super.__internalSet(property, value);
        }
    }

    @Override
    @FrameworkInternal
    public Object __internalGet(String property) {
        switch (property) {
            case NAME_PROPERTY: return this.name;
            case TENANT_KEY_PROPERTY: return this.tenantKey;
            case "customer_order_list": return this.customerOrderList;
            case "order_line_list": return this.orderLineList;
            case "line_inspection_list": return this.lineInspectionList;
            default:
                // Presentation uses the installed Java member mapping; SQL and
                // hydration retain canonical names. These aliases only read.
                switch (property) {
                    case "name": return this.name;
                    case "tenantKey": return this.tenantKey;
                    default: return super.__internalGet(property);
                }
        }
    }

}