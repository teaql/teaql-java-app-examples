
package com.teaql.ordertenantsubqueries.customerorder;

import com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform;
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
public class CustomerOrder extends BaseEntity implements RemoteInput {
    public static String INTERNAL_TYPE = "CustomerOrder";

    // Framework metadata: complete fixed layout, independent of SQL/projection order.
    public static final String __TEAQL_FIELD_LAYOUT_REVISION = "0d42f852940928c2d0da0fd6cf67ff7e97df31b8c94844924b0a7a15ee986362";
    public static final java.util.Map<String, Integer> __TEAQL_FIXED_FIELD_INDEXES =
        java.util.Map.ofEntries(java.util.Map.entry("id", 0), java.util.Map.entry("order_number", 1), java.util.Map.entry("commerce_platform", 2), java.util.Map.entry("version", 3));
    public static final java.util.Map<String, java.util.List<String>> __TEAQL_FIXED_FIELD_MAPPINGS =
        java.util.Map.ofEntries(java.util.Map.entry("id", java.util.List.of("id", "id")), java.util.Map.entry("order_number", java.util.List.of("orderNumber", "order_number")), java.util.Map.entry("commerce_platform", java.util.List.of("commercePlatform", "commerce_platform")), java.util.Map.entry("version", java.util.List.of("version", "version")));
    public static final java.util.Set<String> __TEAQL_FIXED_RELATION_NAMES = java.util.Set.of(
        "order_line_list");
    public static final FieldLayout __TEAQL_FIELD_LAYOUT =
        FieldLayout.installGenerated(FieldLayout.generated(
            CustomerOrder.class, __TEAQL_FIELD_LAYOUT_REVISION,
            __TEAQL_FIXED_FIELD_INDEXES, __TEAQL_FIXED_FIELD_MAPPINGS, __TEAQL_FIXED_RELATION_NAMES,
            JsonFieldNamingProfile.fromModelValue("camelCase")));


    public static final String ORDER_NUMBER_PROPERTY = "order_number";
    public static final String COMMERCE_PLATFORM_PROPERTY = "commerce_platform";
    public static final String ORDER_LINE_LIST_PROPERTY = "order_line_list";
    private String orderNumber;

    private CommercePlatform commercePlatform;

    private SmartList<OrderLine> orderLineList;

    public String getOrderNumber(){
        return this.orderNumber;
    }

    public CommercePlatform getCommercePlatform(){
        return this.commercePlatform;
    }

    public SmartList<OrderLine> getOrderLineList(){
        return this.orderLineList == null ? SmartList.unloaded() : this.orderLineList;
    }
    public CustomerOrder updateOrderNumber(String orderNumber){
        orderNumber = (orderNumber == null ? null : orderNumber.trim());
        if(isPropertyLoaded(ORDER_NUMBER_PROPERTY) && Objects.equals(this.orderNumber, orderNumber)){
            return this;
        }
        handleUpdate(ORDER_NUMBER_PROPERTY, getOrderNumber(), orderNumber);
        this.orderNumber = orderNumber;
        return this;
    }

    public CustomerOrder updateCommercePlatform(CommercePlatform commercePlatform){
        if(isPropertyLoaded(COMMERCE_PLATFORM_PROPERTY) && Objects.equals(this.commercePlatform, commercePlatform)){
            return this;
        }
        handleUpdate(COMMERCE_PLATFORM_PROPERTY, getCommercePlatform(), commercePlatform);
        this.commercePlatform = commercePlatform;
        return this;
    }

    public CustomerOrder addOrderLine(OrderLine orderLine){
        if (orderLine == null){
            return this;
        }

        if(null == this.orderLineList){
            SmartList<OrderLine> teaqlUnloadedItems = SmartList.unloaded();
            this.orderLineList = teaqlUnloadedItems.map(value -> value);
        }

        this.orderLineList.add(orderLine);
        orderLine.updateCustomerOrder(this);
        return this;
    }

    public static CustomerOrder refer(Long id){
        CustomerOrder refer = new CustomerOrder();
        refer.__internalSet("id", id);
        refer.set$status(EntityStatus.REFER);
        return refer;
    }
    @Override
    public String typeName(){
        return INTERNAL_TYPE;
    }

    public CustomerOrder comment(String comment){
        this.setComment(comment);
        return this;
    }

    @Override
    @SuppressWarnings("unchecked")
    public Audited<CustomerOrder> auditAs(String action) {
        return new Audited<>(this, action);
    }

    // ===== Framework Internal: generated switch dispatch =====
    @Override
    @FrameworkInternal
    public void __internalSet(String property, Object value) {
        markPropertyLoaded(property);
        switch (property) {
            case ORDER_NUMBER_PROPERTY: this.orderNumber = (value == null ? null : ((String)value).trim()); break;

            case COMMERCE_PLATFORM_PROPERTY: this.commercePlatform = (CommercePlatform) value; break;

            case "order_line_list": this.orderLineList = (SmartList<OrderLine>) value; break;
            default: super.__internalSet(property, value);
        }
    }

    @Override
    @FrameworkInternal
    public Object __internalGet(String property) {
        switch (property) {
            case ORDER_NUMBER_PROPERTY: return this.orderNumber;
            case COMMERCE_PLATFORM_PROPERTY: return this.commercePlatform;
            case "order_line_list": return this.orderLineList;
            default:
                // Presentation uses the installed Java member mapping; SQL and
                // hydration retain canonical names. These aliases only read.
                switch (property) {
                    case "orderNumber": return this.orderNumber;
                    case "commercePlatform": return this.commercePlatform;
                    default: return super.__internalGet(property);
                }
        }
    }

}