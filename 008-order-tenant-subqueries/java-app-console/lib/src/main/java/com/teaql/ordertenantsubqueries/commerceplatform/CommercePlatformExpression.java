
package com.teaql.ordertenantsubqueries.commerceplatform;

import com.teaql.ordertenantsubqueries.customerorder.CustomerOrder;
import com.teaql.ordertenantsubqueries.customerorder.CustomerOrderListExpression;
import com.teaql.ordertenantsubqueries.lineinspection.LineInspection;
import com.teaql.ordertenantsubqueries.lineinspection.LineInspectionListExpression;
import com.teaql.ordertenantsubqueries.orderline.OrderLine;
import com.teaql.ordertenantsubqueries.orderline.OrderLineListExpression;
import io.teaql.core.UserContext;
import io.teaql.core.value.BaseEntityExpression;
import io.teaql.core.value.Expression;
import io.teaql.core.value.ExpressionAdaptor;
import java.util.function.Function;

public class CommercePlatformExpression<T, E, U extends CommercePlatform> extends ExpressionAdaptor<T, E, U> implements BaseEntityExpression<T, U> {
    public CommercePlatformExpression(Expression<T, U> expression){
        super(expression);
    }

    public CommercePlatformExpression(Expression<T, E> expression, Function<E, U> function){
        super(expression, function);
    }

     public CommercePlatformExpression<T, U, U> save(UserContext userContext){
        return new CommercePlatformExpression(this, $it -> ((CommercePlatform)$it).auditAs("Saved by Expression").save(userContext));
     }

     public CommercePlatformExpression<T, U, U> save(String intent, UserContext userContext){
        return new CommercePlatformExpression(this, $it -> ((CommercePlatform)$it).auditAs(intent).save(userContext));
     }

     public boolean isNull() {
        return resolve() == null;
     }


    public Expression<T, String> getName(){
       return loaded("name", "getName", CommercePlatform::getName);
    }
    public CommercePlatformExpression<T, U, U> updateName(String name){
       return new CommercePlatformExpression(this, $it ->  ((CommercePlatform)$it).updateName(name));
    }

    public Expression<T, String> getTenantKey(){
       return loaded("tenant_key", "getTenantKey", CommercePlatform::getTenantKey);
    }
    public CommercePlatformExpression<T, U, U> updateTenantKey(String tenantKey){
       return new CommercePlatformExpression(this, $it ->  ((CommercePlatform)$it).updateTenantKey(tenantKey));
    }

    public CustomerOrderListExpression<T, U, CustomerOrder> getCustomerOrderList(){
        return new CustomerOrderListExpression(loaded("customer_order_list", "getCustomerOrderList", CommercePlatform::getCustomerOrderList));
    }
    public OrderLineListExpression<T, U, OrderLine> getOrderLineList(){
        return new OrderLineListExpression(loaded("order_line_list", "getOrderLineList", CommercePlatform::getOrderLineList));
    }
    public LineInspectionListExpression<T, U, LineInspection> getLineInspectionList(){
        return new LineInspectionListExpression(loaded("line_inspection_list", "getLineInspectionList", CommercePlatform::getLineInspectionList));
    }
    public CommercePlatformExpression<T, U, U> addCustomerOrder(CustomerOrder customerOrder){
       return new CommercePlatformExpression(this, $it ->  ((CommercePlatform)$it).addCustomerOrder(customerOrder));
    }
    public CommercePlatformExpression<T, U, U> addOrderLine(OrderLine orderLine){
       return new CommercePlatformExpression(this, $it ->  ((CommercePlatform)$it).addOrderLine(orderLine));
    }
    public CommercePlatformExpression<T, U, U> addLineInspection(LineInspection lineInspection){
       return new CommercePlatformExpression(this, $it ->  ((CommercePlatform)$it).addLineInspection(lineInspection));
    }
}