
package com.teaql.ordertenantsubqueries.lineinspection;

import com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform;
import com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatformExpression;
import com.teaql.ordertenantsubqueries.orderline.OrderLine;
import com.teaql.ordertenantsubqueries.orderline.OrderLineExpression;
import io.teaql.core.UserContext;
import io.teaql.core.value.BaseEntityExpression;
import io.teaql.core.value.Expression;
import io.teaql.core.value.ExpressionAdaptor;
import java.util.function.Function;

public class LineInspectionExpression<T, E, U extends LineInspection> extends ExpressionAdaptor<T, E, U> implements BaseEntityExpression<T, U> {
    public LineInspectionExpression(Expression<T, U> expression){
        super(expression);
    }

    public LineInspectionExpression(Expression<T, E> expression, Function<E, U> function){
        super(expression, function);
    }

     public LineInspectionExpression<T, U, U> save(UserContext userContext){
        return new LineInspectionExpression(this, $it -> ((LineInspection)$it).auditAs("Saved by Expression").save(userContext));
     }

     public LineInspectionExpression<T, U, U> save(String intent, UserContext userContext){
        return new LineInspectionExpression(this, $it -> ((LineInspection)$it).auditAs(intent).save(userContext));
     }

     public boolean isNull() {
        return resolve() == null;
     }


    public Expression<T, String> getResultCode(){
       return loaded("result_code", "getResultCode", LineInspection::getResultCode);
    }
    public LineInspectionExpression<T, U, U> updateResultCode(String resultCode){
       return new LineInspectionExpression(this, $it ->  ((LineInspection)$it).updateResultCode(resultCode));
    }

    public OrderLineExpression<T, U, OrderLine> getOrderLine(){
       return new OrderLineExpression(loaded("order_line", "getOrderLine", LineInspection::getOrderLine));
    }

    public LineInspectionExpression<T, U, U> updateOrderLine(OrderLine orderLine){
       return new LineInspectionExpression(this, $it ->  ((LineInspection)$it).updateOrderLine(orderLine));
    }

    public CommercePlatformExpression<T, U, CommercePlatform> getCommercePlatform(){
       return new CommercePlatformExpression(loaded("commerce_platform", "getCommercePlatform", LineInspection::getCommercePlatform));
    }

    public LineInspectionExpression<T, U, U> updateCommercePlatform(CommercePlatform commercePlatform){
       return new LineInspectionExpression(this, $it ->  ((LineInspection)$it).updateCommercePlatform(commercePlatform));
    }

}