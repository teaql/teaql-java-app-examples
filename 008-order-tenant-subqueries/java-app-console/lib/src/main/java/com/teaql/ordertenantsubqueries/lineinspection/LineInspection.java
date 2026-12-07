
package com.teaql.ordertenantsubqueries.lineinspection;

import com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform;
import com.teaql.ordertenantsubqueries.orderline.OrderLine;
import io.teaql.core.Audited;
import io.teaql.core.BaseEntity;
import io.teaql.core.EntityStatus;
import io.teaql.core.FieldLayout;
import io.teaql.core.FrameworkInternal;
import io.teaql.core.RemoteInput;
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
public class LineInspection extends BaseEntity implements RemoteInput {
    public static String INTERNAL_TYPE = "LineInspection";

    // Framework metadata: complete fixed layout, independent of SQL/projection order.
    public static final String __TEAQL_FIELD_LAYOUT_REVISION = "71b464124b4aaa2863b2fd2ad3d1333a8921c07ab266f9c8c8371f40a2d93933";
    public static final java.util.Map<String, Integer> __TEAQL_FIXED_FIELD_INDEXES =
        java.util.Map.ofEntries(java.util.Map.entry("id", 0), java.util.Map.entry("result_code", 1), java.util.Map.entry("order_line", 2), java.util.Map.entry("commerce_platform", 3), java.util.Map.entry("version", 4));
    public static final java.util.Map<String, java.util.List<String>> __TEAQL_FIXED_FIELD_MAPPINGS =
        java.util.Map.ofEntries(java.util.Map.entry("id", java.util.List.of("id", "id")), java.util.Map.entry("result_code", java.util.List.of("resultCode", "result_code")), java.util.Map.entry("order_line", java.util.List.of("orderLine", "order_line")), java.util.Map.entry("commerce_platform", java.util.List.of("commercePlatform", "commerce_platform")), java.util.Map.entry("version", java.util.List.of("version", "version")));
    public static final java.util.Set<String> __TEAQL_FIXED_RELATION_NAMES = java.util.Set.of(
);
    public static final FieldLayout __TEAQL_FIELD_LAYOUT =
        FieldLayout.installGenerated(FieldLayout.generated(
            LineInspection.class, __TEAQL_FIELD_LAYOUT_REVISION,
            __TEAQL_FIXED_FIELD_INDEXES, __TEAQL_FIXED_FIELD_MAPPINGS, __TEAQL_FIXED_RELATION_NAMES,
            JsonFieldNamingProfile.fromModelValue("camelCase")));


    public static final String RESULT_CODE_PROPERTY = "result_code";
    public static final String ORDER_LINE_PROPERTY = "order_line";
    public static final String COMMERCE_PLATFORM_PROPERTY = "commerce_platform";
    private String resultCode;

    private OrderLine orderLine;

    private CommercePlatform commercePlatform;


    public String getResultCode(){
        return this.resultCode;
    }

    public OrderLine getOrderLine(){
        return this.orderLine;
    }

    public CommercePlatform getCommercePlatform(){
        return this.commercePlatform;
    }

    public LineInspection updateResultCode(String resultCode){
        resultCode = (resultCode == null ? null : resultCode.trim());
        if(isPropertyLoaded(RESULT_CODE_PROPERTY) && Objects.equals(this.resultCode, resultCode)){
            return this;
        }
        handleUpdate(RESULT_CODE_PROPERTY, getResultCode(), resultCode);
        this.resultCode = resultCode;
        return this;
    }

    public LineInspection updateOrderLine(OrderLine orderLine){
        if(isPropertyLoaded(ORDER_LINE_PROPERTY) && Objects.equals(this.orderLine, orderLine)){
            return this;
        }
        handleUpdate(ORDER_LINE_PROPERTY, getOrderLine(), orderLine);
        this.orderLine = orderLine;
        return this;
    }

    public LineInspection updateCommercePlatform(CommercePlatform commercePlatform){
        if(isPropertyLoaded(COMMERCE_PLATFORM_PROPERTY) && Objects.equals(this.commercePlatform, commercePlatform)){
            return this;
        }
        handleUpdate(COMMERCE_PLATFORM_PROPERTY, getCommercePlatform(), commercePlatform);
        this.commercePlatform = commercePlatform;
        return this;
    }


    public static LineInspection refer(Long id){
        LineInspection refer = new LineInspection();
        refer.__internalSet("id", id);
        refer.set$status(EntityStatus.REFER);
        return refer;
    }
    @Override
    public String typeName(){
        return INTERNAL_TYPE;
    }

    public LineInspection comment(String comment){
        this.setComment(comment);
        return this;
    }

    @Override
    @SuppressWarnings("unchecked")
    public Audited<LineInspection> auditAs(String action) {
        return new Audited<>(this, action);
    }

    // ===== Framework Internal: generated switch dispatch =====
    @Override
    @FrameworkInternal
    public void __internalSet(String property, Object value) {
        markPropertyLoaded(property);
        switch (property) {
            case RESULT_CODE_PROPERTY: this.resultCode = (value == null ? null : ((String)value).trim()); break;

            case ORDER_LINE_PROPERTY: this.orderLine = (OrderLine) value; break;

            case COMMERCE_PLATFORM_PROPERTY: this.commercePlatform = (CommercePlatform) value; break;

            default: super.__internalSet(property, value);
        }
    }

    @Override
    @FrameworkInternal
    public Object __internalGet(String property) {
        switch (property) {
            case RESULT_CODE_PROPERTY: return this.resultCode;
            case ORDER_LINE_PROPERTY: return this.orderLine;
            case COMMERCE_PLATFORM_PROPERTY: return this.commercePlatform;
            default:
                // Presentation uses the installed Java member mapping; SQL and
                // hydration retain canonical names. These aliases only read.
                switch (property) {
                    case "resultCode": return this.resultCode;
                    case "orderLine": return this.orderLine;
                    case "commercePlatform": return this.commercePlatform;
                    default: return super.__internalGet(property);
                }
        }
    }

}