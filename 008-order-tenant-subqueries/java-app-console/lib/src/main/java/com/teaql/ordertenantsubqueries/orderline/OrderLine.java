
package com.teaql.ordertenantsubqueries.orderline;

import com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform;
import com.teaql.ordertenantsubqueries.customerorder.CustomerOrder;
import com.teaql.ordertenantsubqueries.lineinspection.LineInspection;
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
public class OrderLine extends BaseEntity implements RemoteInput {
    public static String INTERNAL_TYPE = "OrderLine";

    // Framework metadata: complete fixed layout, independent of SQL/projection order.
    public static final String __TEAQL_FIELD_LAYOUT_REVISION = "fbee12c5d1f80b7eaf915f2a641be5f851f2d64eddc63f211e766b1a978a7de9";
    public static final java.util.Map<String, Integer> __TEAQL_FIXED_FIELD_INDEXES =
        java.util.Map.ofEntries(java.util.Map.entry("id", 0), java.util.Map.entry("sku", 1), java.util.Map.entry("customer_order", 2), java.util.Map.entry("commerce_platform", 3), java.util.Map.entry("version", 4));
    public static final java.util.Map<String, java.util.List<String>> __TEAQL_FIXED_FIELD_MAPPINGS =
        java.util.Map.ofEntries(java.util.Map.entry("id", java.util.List.of("id", "id")), java.util.Map.entry("sku", java.util.List.of("sku", "sku")), java.util.Map.entry("customer_order", java.util.List.of("customerOrder", "customer_order")), java.util.Map.entry("commerce_platform", java.util.List.of("commercePlatform", "commerce_platform")), java.util.Map.entry("version", java.util.List.of("version", "version")));
    public static final java.util.Set<String> __TEAQL_FIXED_RELATION_NAMES = java.util.Set.of(
        "line_inspection_list");
    public static final FieldLayout __TEAQL_FIELD_LAYOUT =
        FieldLayout.installGenerated(FieldLayout.generated(
            OrderLine.class, __TEAQL_FIELD_LAYOUT_REVISION,
            __TEAQL_FIXED_FIELD_INDEXES, __TEAQL_FIXED_FIELD_MAPPINGS, __TEAQL_FIXED_RELATION_NAMES,
            JsonFieldNamingProfile.fromModelValue("camelCase")));


    public static final String SKU_PROPERTY = "sku";
    public static final String CUSTOMER_ORDER_PROPERTY = "customer_order";
    public static final String COMMERCE_PLATFORM_PROPERTY = "commerce_platform";
    public static final String LINE_INSPECTION_LIST_PROPERTY = "line_inspection_list";
    private String sku;

    private CustomerOrder customerOrder;

    private CommercePlatform commercePlatform;

    private SmartList<LineInspection> lineInspectionList;

    public String getSku(){
        return this.sku;
    }

    public CustomerOrder getCustomerOrder(){
        return this.customerOrder;
    }

    public CommercePlatform getCommercePlatform(){
        return this.commercePlatform;
    }

    public SmartList<LineInspection> getLineInspectionList(){
        return this.lineInspectionList == null ? SmartList.unloaded() : this.lineInspectionList;
    }
    public OrderLine updateSku(String sku){
        sku = (sku == null ? null : sku.trim());
        if(isPropertyLoaded(SKU_PROPERTY) && Objects.equals(this.sku, sku)){
            return this;
        }
        handleUpdate(SKU_PROPERTY, getSku(), sku);
        this.sku = sku;
        return this;
    }

    public OrderLine updateCustomerOrder(CustomerOrder customerOrder){
        if(isPropertyLoaded(CUSTOMER_ORDER_PROPERTY) && Objects.equals(this.customerOrder, customerOrder)){
            return this;
        }
        handleUpdate(CUSTOMER_ORDER_PROPERTY, getCustomerOrder(), customerOrder);
        this.customerOrder = customerOrder;
        return this;
    }

    public OrderLine updateCommercePlatform(CommercePlatform commercePlatform){
        if(isPropertyLoaded(COMMERCE_PLATFORM_PROPERTY) && Objects.equals(this.commercePlatform, commercePlatform)){
            return this;
        }
        handleUpdate(COMMERCE_PLATFORM_PROPERTY, getCommercePlatform(), commercePlatform);
        this.commercePlatform = commercePlatform;
        return this;
    }

    public OrderLine addLineInspection(LineInspection lineInspection){
        if (lineInspection == null){
            return this;
        }

        if(null == this.lineInspectionList){
            SmartList<LineInspection> teaqlUnloadedItems = SmartList.unloaded();
            this.lineInspectionList = teaqlUnloadedItems.map(value -> value);
        }

        this.lineInspectionList.add(lineInspection);
        lineInspection.updateOrderLine(this);
        return this;
    }

    public static OrderLine refer(Long id){
        OrderLine refer = new OrderLine();
        refer.__internalSet("id", id);
        refer.set$status(EntityStatus.REFER);
        return refer;
    }
    @Override
    public String typeName(){
        return INTERNAL_TYPE;
    }

    public OrderLine comment(String comment){
        this.setComment(comment);
        return this;
    }

    @Override
    @SuppressWarnings("unchecked")
    public Audited<OrderLine> auditAs(String action) {
        return new Audited<>(this, action);
    }

    // ===== Framework Internal: generated switch dispatch =====
    @Override
    @FrameworkInternal
    public void __internalSet(String property, Object value) {
        markPropertyLoaded(property);
        switch (property) {
            case SKU_PROPERTY: this.sku = (value == null ? null : ((String)value).trim()); break;

            case CUSTOMER_ORDER_PROPERTY: this.customerOrder = (CustomerOrder) value; break;

            case COMMERCE_PLATFORM_PROPERTY: this.commercePlatform = (CommercePlatform) value; break;

            case "line_inspection_list": this.lineInspectionList = (SmartList<LineInspection>) value; break;
            default: super.__internalSet(property, value);
        }
    }

    @Override
    @FrameworkInternal
    public Object __internalGet(String property) {
        switch (property) {
            case SKU_PROPERTY: return this.sku;
            case CUSTOMER_ORDER_PROPERTY: return this.customerOrder;
            case COMMERCE_PLATFORM_PROPERTY: return this.commercePlatform;
            case "line_inspection_list": return this.lineInspectionList;
            default:
                // Presentation uses the installed Java member mapping; SQL and
                // hydration retain canonical names. These aliases only read.
                switch (property) {
                    case "sku": return this.sku;
                    case "customerOrder": return this.customerOrder;
                    case "commercePlatform": return this.commercePlatform;
                    default: return super.__internalGet(property);
                }
        }
    }

}