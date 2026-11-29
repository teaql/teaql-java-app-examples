
package com.teaql.ordertenantsubqueries.orderline;

import com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform;
import com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatformExpression;
import com.teaql.ordertenantsubqueries.customerorder.CustomerOrder;
import com.teaql.ordertenantsubqueries.customerorder.CustomerOrderExpression;
import com.teaql.ordertenantsubqueries.lineinspection.LineInspection;
import com.teaql.ordertenantsubqueries.lineinspection.LineInspectionListExpression;
import io.teaql.core.UserContext;
import io.teaql.core.value.BaseEntityExpression;
import io.teaql.core.value.Expression;
import io.teaql.core.value.ExpressionAdaptor;
import java.util.function.Function;

public class OrderLineExpression<T, E, U extends OrderLine> extends ExpressionAdaptor<T, E, U> implements BaseEntityExpression<T, U> {
    public OrderLineExpression(Expression<T, U> expression){
        super(expression);
    }

    public OrderLineExpression(Expression<T, E> expression, Function<E, U> function){
        super(expression, function);
    }

     public OrderLineExpression<T, U, U> save(UserContext userContext){
        return new OrderLineExpression(this, $it -> ((OrderLine)$it).auditAs("Saved by Expression").save(userContext));
     }

     public OrderLineExpression<T, U, U> save(String intent, UserContext userContext){
        return new OrderLineExpression(this, $it -> ((OrderLine)$it).auditAs(intent).save(userContext));
     }

     public boolean isNull() {
        return resolve() == null;
     }


    public Expression<T, String> getSku(){
       return loaded("sku", "getSku", OrderLine::getSku);
    }
    public OrderLineExpression<T, U, U> updateSku(String sku){
       return new OrderLineExpression(this, $it ->  ((OrderLine)$it).updateSku(sku));
    }

    public CustomerOrderExpression<T, U, CustomerOrder> getCustomerOrder(){
       return new CustomerOrderExpression(loaded("customer_order", "getCustomerOrder", OrderLine::getCustomerOrder));
    }

    public OrderLineExpression<T, U, U> updateCustomerOrder(CustomerOrder customerOrder){
       return new OrderLineExpression(this, $it ->  ((OrderLine)$it).updateCustomerOrder(customerOrder));
    }

    public CommercePlatformExpression<T, U, CommercePlatform> getCommercePlatform(){
       return new CommercePlatformExpression(loaded("commerce_platform", "getCommercePlatform", OrderLine::getCommercePlatform));
    }

    public OrderLineExpression<T, U, U> updateCommercePlatform(CommercePlatform commercePlatform){
       return new OrderLineExpression(this, $it ->  ((OrderLine)$it).updateCommercePlatform(commercePlatform));
    }

    public LineInspectionListExpression<T, U, LineInspection> getLineInspectionList(){
        return new LineInspectionListExpression(loaded("line_inspection_list", "getLineInspectionList", OrderLine::getLineInspectionList));
    }
    public OrderLineExpression<T, U, U> addLineInspection(LineInspection lineInspection){
       return new OrderLineExpression(this, $it ->  ((OrderLine)$it).addLineInspection(lineInspection));
    }
}