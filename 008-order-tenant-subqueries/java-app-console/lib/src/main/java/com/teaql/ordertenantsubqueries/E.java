
package com.teaql.ordertenantsubqueries;

import com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform;
import com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatformExpression;
import com.teaql.ordertenantsubqueries.customerorder.CustomerOrder;
import com.teaql.ordertenantsubqueries.customerorder.CustomerOrderExpression;
import com.teaql.ordertenantsubqueries.lineinspection.LineInspection;
import com.teaql.ordertenantsubqueries.lineinspection.LineInspectionExpression;
import com.teaql.ordertenantsubqueries.orderline.OrderLine;
import com.teaql.ordertenantsubqueries.orderline.OrderLineExpression;
import io.teaql.core.checker.JsonFieldNamingProfile;
import io.teaql.core.value.ValueExpression;

public class E  {
  public static CommercePlatformExpression<CommercePlatform, CommercePlatform, CommercePlatform> commercePlatform(CommercePlatform commercePlatform){
      return new CommercePlatformExpression(new ValueExpression(commercePlatform, JsonFieldNamingProfile.fromModelValue("camelCase"), "E.commercePlatform(<root>)"));
  }
  public static CustomerOrderExpression<CustomerOrder, CustomerOrder, CustomerOrder> customerOrder(CustomerOrder customerOrder){
      return new CustomerOrderExpression(new ValueExpression(customerOrder, JsonFieldNamingProfile.fromModelValue("camelCase"), "E.customerOrder(<root>)"));
  }
  public static OrderLineExpression<OrderLine, OrderLine, OrderLine> orderLine(OrderLine orderLine){
      return new OrderLineExpression(new ValueExpression(orderLine, JsonFieldNamingProfile.fromModelValue("camelCase"), "E.orderLine(<root>)"));
  }
  public static LineInspectionExpression<LineInspection, LineInspection, LineInspection> lineInspection(LineInspection lineInspection){
      return new LineInspectionExpression(new ValueExpression(lineInspection, JsonFieldNamingProfile.fromModelValue("camelCase"), "E.lineInspection(<root>)"));
  }
}