
package com.teaql.ordertenantsubqueries;

import io.teaql.core.criteria.Operator;

public class Q  {
  public static com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatformRequest<com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform> commercePlatforms(){
      return new com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatformRequest(com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform.class).selectSelf().withVersion(Operator.GREATER_THAN, 0l);
  }
  public static com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatformRequest<com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform> commercePlatformsWithMinimalFields(){
      return new com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatformRequest(com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform.class).withVersion(Operator.GREATER_THAN, 0l);
  }



  public static com.teaql.ordertenantsubqueries.customerorder.CustomerOrderRequest<com.teaql.ordertenantsubqueries.customerorder.CustomerOrder> customerOrders(){
      return new com.teaql.ordertenantsubqueries.customerorder.CustomerOrderRequest(com.teaql.ordertenantsubqueries.customerorder.CustomerOrder.class).selectSelf().withVersion(Operator.GREATER_THAN, 0l);
  }
  public static com.teaql.ordertenantsubqueries.customerorder.CustomerOrderRequest<com.teaql.ordertenantsubqueries.customerorder.CustomerOrder> customerOrdersWithMinimalFields(){
      return new com.teaql.ordertenantsubqueries.customerorder.CustomerOrderRequest(com.teaql.ordertenantsubqueries.customerorder.CustomerOrder.class).withVersion(Operator.GREATER_THAN, 0l);
  }



  public static com.teaql.ordertenantsubqueries.orderline.OrderLineRequest<com.teaql.ordertenantsubqueries.orderline.OrderLine> orderLines(){
      return new com.teaql.ordertenantsubqueries.orderline.OrderLineRequest(com.teaql.ordertenantsubqueries.orderline.OrderLine.class).selectSelf().withVersion(Operator.GREATER_THAN, 0l);
  }
  public static com.teaql.ordertenantsubqueries.orderline.OrderLineRequest<com.teaql.ordertenantsubqueries.orderline.OrderLine> orderLinesWithMinimalFields(){
      return new com.teaql.ordertenantsubqueries.orderline.OrderLineRequest(com.teaql.ordertenantsubqueries.orderline.OrderLine.class).withVersion(Operator.GREATER_THAN, 0l);
  }



  public static com.teaql.ordertenantsubqueries.lineinspection.LineInspectionRequest<com.teaql.ordertenantsubqueries.lineinspection.LineInspection> lineInspections(){
      return new com.teaql.ordertenantsubqueries.lineinspection.LineInspectionRequest(com.teaql.ordertenantsubqueries.lineinspection.LineInspection.class).selectSelf().withVersion(Operator.GREATER_THAN, 0l);
  }
  public static com.teaql.ordertenantsubqueries.lineinspection.LineInspectionRequest<com.teaql.ordertenantsubqueries.lineinspection.LineInspection> lineInspectionsWithMinimalFields(){
      return new com.teaql.ordertenantsubqueries.lineinspection.LineInspectionRequest(com.teaql.ordertenantsubqueries.lineinspection.LineInspection.class).withVersion(Operator.GREATER_THAN, 0l);
  }



}