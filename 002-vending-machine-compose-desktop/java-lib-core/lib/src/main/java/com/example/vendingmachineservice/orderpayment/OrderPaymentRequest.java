package com.example.vendingmachineservice.orderpayment;

import com.example.vendingmachineservice.Q;
import com.example.vendingmachineservice.paymentmethod.PaymentMethod;
import com.example.vendingmachineservice.paymentmethod.PaymentMethodRequest;
import com.example.vendingmachineservice.paymentstatus.PaymentStatus;
import com.example.vendingmachineservice.paymentstatus.PaymentStatusRequest;
import com.example.vendingmachineservice.vendingorder.VendingOrder;
import com.example.vendingmachineservice.vendingorder.VendingOrderRequest;
import io.teaql.core.AggrFunction;
import io.teaql.core.BaseRequest;
import io.teaql.core.PropertyReference;
import io.teaql.core.SearchCriteria;
import io.teaql.core.SubQuerySearchCriteria;
import io.teaql.core.criteria.Operator;
import io.teaql.core.criteria.TwoOperatorCriteria;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

public class OrderPaymentRequest<T extends OrderPayment> extends BaseRequest<T> {

    /**
     * @deprecated AI agents and business code must use the generated Q facade
     *             instead of constructing request builders directly.
     */
    @Deprecated
    public OrderPaymentRequest(Class<T> returnType){
        super(returnType);
        selectId();
        selectVersion();
    }

    public OrderPaymentRequest<T> comment(String comment){
         super.internalComment(comment);
         return this;
    }

    // purpose() 继承自 BaseRequest，返回 ExecutableRequest（终结方法）

    public OrderPaymentRequest<T> returnType(Class<? extends T> returnType){
        super.setReturnType(returnType);
        return this;
    }

    public OrderPaymentRequest<T> enableAggregationCache(long cacheExpiredMillis){
        super.enableAggregationCache();
        super.aggregateCacheTime(cacheExpiredMillis);
        return this;
    }

    public OrderPaymentRequest<T> enableAggregationCache(){
        return enableAggregationCache(0l);
    }


    public OrderPaymentRequest<T> propagateAggregationCache(long cacheExpiredMillis){
        super.propagateAggregationCache(cacheExpiredMillis);
        return this;
    }

    public OrderPaymentRequest<T> appendSearchCriteria(SearchCriteria searchCriteria){
        return (OrderPaymentRequest<T>)super.appendSearchCriteria(searchCriteria);
    }

    public OrderPaymentRequest<T> filter(String property1, Operator operator, String property2){
        return appendSearchCriteria(new TwoOperatorCriteria(operator, new PropertyReference(property1), new PropertyReference(property2)));
    }


    public OrderPaymentRequest<T> matchingAnyOf(OrderPaymentRequest orderPayment){
        super.internalMatchAny(orderPayment);
        return this;
    }

    public OrderPaymentRequest<T> enhanceChildrenIfNeeded(){
        return this;
    }

    public OrderPaymentRequest<T> withDeletedRows(){
        super.withDeletedRows();
        return this;
    }

    public OrderPaymentRequest<T> deletedRowsOnly(){
        super.deletedRowsOnly();
        return this;
    }

    public OrderPaymentRequest<T> selectSelf(){
        super.selectSelf();
        return selectId().selectVendingOrderIdOnly().selectPaymentMethodIdOnly().selectStatusIdOnly().selectAmount().selectPayTime().selectVersion();
    }

    public OrderPaymentRequest<T> selectSelfFields(){
        return selectSelf();
    }

    public OrderPaymentRequest<T> selectAll(){
        super.selectAll();
        return selectId().selectVendingOrder().selectPaymentMethod().selectStatus().selectAmount().selectPayTime().selectVersion();
    }

    public OrderPaymentRequest<T> selectChildren(){
        super.selectAny();
        return selectId().selectVendingOrder().selectPaymentMethod().selectStatus().selectAmount().selectPayTime().selectVersion();
    }


    public OrderPaymentRequest<T> selectId(){
       selectProperty(OrderPayment.ID_PROPERTY);
       return this;
    }

    /**
     * fill the id with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  id) to fetch id property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public OrderPaymentRequest<T> unselectId(){
       unselectProperty(OrderPayment.ID_PROPERTY);
       return this;
    }
    public OrderPaymentRequest<T> selectVendingOrderIdOnly(){
       selectProperty(OrderPayment.VENDING_ORDER_PROPERTY);
       return this;
    }

    public OrderPaymentRequest<T> selectVendingOrder(){
        return selectVendingOrderWith(Q.vendingOrders().unlimited().selectSelf());
    }

    public OrderPaymentRequest<T> selectVendingOrderWith(VendingOrderRequest vendingOrder){
       selectProperty(OrderPayment.VENDING_ORDER_PROPERTY);
       enhanceRelation(OrderPayment.VENDING_ORDER_PROPERTY, vendingOrder);
       return this;
    }

    public OrderPaymentRequest<T> unselectVendingOrder(){
       unselectProperty(OrderPayment.VENDING_ORDER_PROPERTY);
       return this;
    }
    public OrderPaymentRequest<T> selectPaymentMethodIdOnly(){
       selectProperty(OrderPayment.PAYMENT_METHOD_PROPERTY);
       return this;
    }

    public OrderPaymentRequest<T> selectPaymentMethod(){
        return selectPaymentMethodWith(Q.paymentMethods().unlimited().selectSelf());
    }

    public OrderPaymentRequest<T> selectPaymentMethodWith(PaymentMethodRequest paymentMethod){
       selectProperty(OrderPayment.PAYMENT_METHOD_PROPERTY);
       enhanceRelation(OrderPayment.PAYMENT_METHOD_PROPERTY, paymentMethod);
       return this;
    }

    public OrderPaymentRequest<T> unselectPaymentMethod(){
       unselectProperty(OrderPayment.PAYMENT_METHOD_PROPERTY);
       return this;
    }
    public OrderPaymentRequest<T> selectStatusIdOnly(){
       selectProperty(OrderPayment.STATUS_PROPERTY);
       return this;
    }

    public OrderPaymentRequest<T> selectStatus(){
        return selectStatusWith(Q.paymentStatuses().unlimited().selectSelf());
    }

    public OrderPaymentRequest<T> selectStatusWith(PaymentStatusRequest status){
       selectProperty(OrderPayment.STATUS_PROPERTY);
       enhanceRelation(OrderPayment.STATUS_PROPERTY, status);
       return this;
    }

    public OrderPaymentRequest<T> unselectStatus(){
       unselectProperty(OrderPayment.STATUS_PROPERTY);
       return this;
    }
    public OrderPaymentRequest<T> selectAmount(){
       selectProperty(OrderPayment.AMOUNT_PROPERTY);
       return this;
    }

    /**
     * fill the amount with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  amount) to fetch amount property.
     * @param rawSqlSegment  customized rawSqlSegment
     */


    /**
     * fill the amount with customized aggrFunction, TEAQL uses ({aggrFunction}(amount) AS amount to fetch amount property.
     * @param aggrFunction  aggrFunction
     */
    public OrderPaymentRequest<T> selectAmount(AggrFunction aggrFunction){
       selectProperty(OrderPayment.AMOUNT_PROPERTY, aggrFunction);
       return this;
    }


    public OrderPaymentRequest<T> unselectAmount(){
       unselectProperty(OrderPayment.AMOUNT_PROPERTY);
       return this;
    }
    public OrderPaymentRequest<T> selectPayTime(){
       selectProperty(OrderPayment.PAY_TIME_PROPERTY);
       return this;
    }

    /**
     * fill the payTime with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  payTime) to fetch payTime property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public OrderPaymentRequest<T> unselectPayTime(){
       unselectProperty(OrderPayment.PAY_TIME_PROPERTY);
       return this;
    }
    public OrderPaymentRequest<T> selectVersion(){
       selectProperty(OrderPayment.VERSION_PROPERTY);
       return this;
    }

    /**
     * fill the version with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  version) to fetch version property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public OrderPaymentRequest<T> unselectVersion(){
       unselectProperty(OrderPayment.VERSION_PROPERTY);
       return this;
    }

    public OrderPaymentRequest<T> withId(Operator operator, Object... values){
       return appendSearchCriteria(createIdCriteria(operator, values));
    }

    public SearchCriteria createIdCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(OrderPayment.ID_PROPERTY, operator, values);
    }

    public OrderPaymentRequest<T> withIdIs(Long id){
       return withId(Operator.EQUAL, id);
    }
    public OrderPaymentRequest<T> withIdIn(Long... id){
       return withId(Operator.EQUAL, (Object[])id);
    }



    public OrderPaymentRequest<T> filterByVendingOrder(VendingOrder... vendingOrder){
      if (vendingOrder == null || vendingOrder.length == 0) {
        throw new IllegalArgumentException("filterByVendingOrder parameter vendingOrder cannot be empty");
      }
      return appendSearchCriteria(createVendingOrderCriteria(Operator.EQUAL, (Object[])vendingOrder));
    }

    public OrderPaymentRequest<T> withVendingOrder(Operator operator, Object... values){
       return appendSearchCriteria(createVendingOrderCriteria(operator, values));
    }

    public OrderPaymentRequest<T> withVendingOrderIsUnknown(){
       return withVendingOrder(Operator.IS_NULL);
    }

    public OrderPaymentRequest<T> withVendingOrderIsKnown(){
       return withVendingOrder(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createVendingOrderCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(OrderPayment.VENDING_ORDER_PROPERTY, operator, values);
    }

    public OrderPaymentRequest<T> filterByVendingOrder(Long vendingOrder){
      if(vendingOrder == null){
         return this;
      }
      return withVendingOrder(Operator.EQUAL, vendingOrder);
    }
    public OrderPaymentRequest<T> withVendingOrderMatching(VendingOrderRequest vendingOrder){
       return appendSearchCriteria(new SubQuerySearchCriteria(OrderPayment.VENDING_ORDER_PROPERTY, vendingOrder, VendingOrder.ID_PROPERTY));
    }

    public OrderPaymentRequest<T> filterByPaymentMethod(PaymentMethod... paymentMethod){
      if (paymentMethod == null || paymentMethod.length == 0) {
        throw new IllegalArgumentException("filterByPaymentMethod parameter paymentMethod cannot be empty");
      }
      return appendSearchCriteria(createPaymentMethodCriteria(Operator.EQUAL, (Object[])paymentMethod));
    }

    public OrderPaymentRequest<T> withPaymentMethod(Operator operator, Object... values){
       return appendSearchCriteria(createPaymentMethodCriteria(operator, values));
    }

    public OrderPaymentRequest<T> withPaymentMethodIsUnknown(){
       return withPaymentMethod(Operator.IS_NULL);
    }

    public OrderPaymentRequest<T> withPaymentMethodIsKnown(){
       return withPaymentMethod(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createPaymentMethodCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(OrderPayment.PAYMENT_METHOD_PROPERTY, operator, values);
    }

    public OrderPaymentRequest<T> filterByPaymentMethod(Long paymentMethod){
      if(paymentMethod == null){
         return this;
      }
      return withPaymentMethod(Operator.EQUAL, paymentMethod);
    }
    public OrderPaymentRequest<T> withPaymentMethodMatching(PaymentMethodRequest paymentMethod){
       return appendSearchCriteria(new SubQuerySearchCriteria(OrderPayment.PAYMENT_METHOD_PROPERTY, paymentMethod, PaymentMethod.ID_PROPERTY));
    }

    public OrderPaymentRequest<T> filterByStatus(PaymentStatus... status){
      if (status == null || status.length == 0) {
        throw new IllegalArgumentException("filterByStatus parameter status cannot be empty");
      }
      return appendSearchCriteria(createStatusCriteria(Operator.EQUAL, (Object[])status));
    }

    public OrderPaymentRequest<T> withStatus(Operator operator, Object... values){
       return appendSearchCriteria(createStatusCriteria(operator, values));
    }

    public OrderPaymentRequest<T> withStatusIsUnknown(){
       return withStatus(Operator.IS_NULL);
    }

    public OrderPaymentRequest<T> withStatusIsKnown(){
       return withStatus(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createStatusCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(OrderPayment.STATUS_PROPERTY, operator, values);
    }

    public OrderPaymentRequest<T> filterByStatus(Long status){
      if(status == null){
         return this;
      }
      return withStatus(Operator.EQUAL, status);
    }
    public OrderPaymentRequest<T> withStatusMatching(PaymentStatusRequest status){
       return appendSearchCriteria(new SubQuerySearchCriteria(OrderPayment.STATUS_PROPERTY, status, PaymentStatus.ID_PROPERTY));
    }

    public OrderPaymentRequest<T> filterByAmount(BigDecimal... amount){
      if (amount == null || amount.length == 0) {
        throw new IllegalArgumentException("filterByAmount parameter amount cannot be empty");
      }
      return appendSearchCriteria(createAmountCriteria(Operator.EQUAL, (Object[])amount));
    }

    public OrderPaymentRequest<T> withAmount(Operator operator, Object... values){
       return appendSearchCriteria(createAmountCriteria(operator, values));
    }

    public OrderPaymentRequest<T> withAmountIsUnknown(){
       return withAmount(Operator.IS_NULL);
    }

    public OrderPaymentRequest<T> withAmountIsKnown(){
       return withAmount(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createAmountCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(OrderPayment.AMOUNT_PROPERTY, operator, values);
    }

    public OrderPaymentRequest<T> withAmountGreaterThan(BigDecimal amount){
       return withAmount(Operator.GREATER_THAN, amount);
    }

    public OrderPaymentRequest<T> withAmountGreaterThanOrEqualTo(BigDecimal amount){
       return withAmount(Operator.GREATER_THAN_OR_EQUAL, amount);
    }

    public OrderPaymentRequest<T> withAmountLessThan(BigDecimal amount){
       return withAmount(Operator.LESS_THAN, amount);
    }

    public OrderPaymentRequest<T> withAmountLessThanOrEqualTo(BigDecimal amount){
       return withAmount(Operator.LESS_THAN_OR_EQUAL, amount);
    }

    public OrderPaymentRequest<T> withAmountBetween(BigDecimal startOfAmount, BigDecimal endOfAmount){
       return withAmount(Operator.BETWEEN, startOfAmount, endOfAmount);
    }



    public OrderPaymentRequest<T> filterByPayTime(LocalDateTime... payTime){
      if (payTime == null || payTime.length == 0) {
        throw new IllegalArgumentException("filterByPayTime parameter payTime cannot be empty");
      }
      return appendSearchCriteria(createPayTimeCriteria(Operator.EQUAL, (Object[])payTime));
    }

    public OrderPaymentRequest<T> withPayTime(Operator operator, Object... values){
       return appendSearchCriteria(createPayTimeCriteria(operator, values));
    }

    public OrderPaymentRequest<T> withPayTimeIsUnknown(){
       return withPayTime(Operator.IS_NULL);
    }

    public OrderPaymentRequest<T> withPayTimeIsKnown(){
       return withPayTime(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createPayTimeCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(OrderPayment.PAY_TIME_PROPERTY, operator, values);
    }

    public OrderPaymentRequest<T> withPayTimeGreaterThan(LocalDateTime payTime){
       return withPayTime(Operator.GREATER_THAN, payTime);
    }

    public OrderPaymentRequest<T> withPayTimeGreaterThanOrEqualTo(LocalDateTime payTime){
       return withPayTime(Operator.GREATER_THAN_OR_EQUAL, payTime);
    }

    public OrderPaymentRequest<T> withPayTimeLessThan(LocalDateTime payTime){
       return withPayTime(Operator.LESS_THAN, payTime);
    }

    public OrderPaymentRequest<T> withPayTimeLessThanOrEqualTo(LocalDateTime payTime){
       return withPayTime(Operator.LESS_THAN_OR_EQUAL, payTime);
    }

    public OrderPaymentRequest<T> withPayTimeBetween(LocalDateTime startOfPayTime, LocalDateTime endOfPayTime){
       return withPayTime(Operator.BETWEEN, startOfPayTime, endOfPayTime);
    }
    public OrderPaymentRequest<T> withPayTimeBefore(LocalDateTime payTime){
       return withPayTime(Operator.LESS_THAN, payTime);
    }

    public OrderPaymentRequest<T> withPayTimeBefore(Date payTime){
       return withPayTime(Operator.LESS_THAN, payTime);
    }

    public OrderPaymentRequest<T> withPayTimeAfter(LocalDateTime payTime){
       return withPayTime(Operator.GREATER_THAN, payTime);
    }

    public OrderPaymentRequest<T> withPayTimeAfter(Date payTime){
       return withPayTime(Operator.GREATER_THAN, payTime);
    }

    public OrderPaymentRequest<T> withPayTimeBetween(Date startOfPayTime, Date endOfPayTime){
       return withPayTime(Operator.BETWEEN, startOfPayTime, endOfPayTime);
    }




    public OrderPaymentRequest<T> filterByVersion(Long... version){
      if (version == null || version.length == 0) {
        throw new IllegalArgumentException("filterByVersion parameter version cannot be empty");
      }
      return appendSearchCriteria(createVersionCriteria(Operator.EQUAL, (Object[])version));
    }

    public OrderPaymentRequest<T> withVersion(Operator operator, Object... values){
       return appendSearchCriteria(createVersionCriteria(operator, values));
    }

    public OrderPaymentRequest<T> withVersionIsUnknown(){
       return withVersion(Operator.IS_NULL);
    }

    public OrderPaymentRequest<T> withVersionIsKnown(){
       return withVersion(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createVersionCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(OrderPayment.VERSION_PROPERTY, operator, values);
    }

    public OrderPaymentRequest<T> withVersionGreaterThan(Long version){
       return withVersion(Operator.GREATER_THAN, version);
    }

    public OrderPaymentRequest<T> withVersionGreaterThanOrEqualTo(Long version){
       return withVersion(Operator.GREATER_THAN_OR_EQUAL, version);
    }

    public OrderPaymentRequest<T> withVersionLessThan(Long version){
       return withVersion(Operator.LESS_THAN, version);
    }

    public OrderPaymentRequest<T> withVersionLessThanOrEqualTo(Long version){
       return withVersion(Operator.LESS_THAN_OR_EQUAL, version);
    }

    public OrderPaymentRequest<T> withVersionBetween(Long startOfVersion, Long endOfVersion){
       return withVersion(Operator.BETWEEN, startOfVersion, endOfVersion);
    }


    public OrderPaymentRequest<T> count(){
        super.count();
        return this;
    }
    public OrderPaymentRequest<T> countAs(String retName){
        super.count(retName);
        return this;
    }
    public OrderPaymentRequest minAmount(){
        return minAmountAs(prefix("minOf",OrderPayment.AMOUNT_PROPERTY));
    }

    public OrderPaymentRequest minAmountAs(String retName){
        super.min(retName, OrderPayment.AMOUNT_PROPERTY);
        return this;
    }
    public OrderPaymentRequest maxAmount(){
        return maxAmountAs(prefix("maxOf",OrderPayment.AMOUNT_PROPERTY));
    }

    public OrderPaymentRequest maxAmountAs(String retName){
        super.max(retName, OrderPayment.AMOUNT_PROPERTY);
        return this;
    }
    public OrderPaymentRequest sumAmount(){
        return sumAmountAs(prefix("sumOf",OrderPayment.AMOUNT_PROPERTY));
    }

    public OrderPaymentRequest sumAmountAs(String retName){
        super.sum(retName, OrderPayment.AMOUNT_PROPERTY);
        return this;
    }
    public OrderPaymentRequest avgAmount(){
        return avgAmountAs(prefix("avgOf",OrderPayment.AMOUNT_PROPERTY));
    }

    public OrderPaymentRequest avgAmountAs(String retName){
        super.avg(retName, OrderPayment.AMOUNT_PROPERTY);
        return this;
    }
    public OrderPaymentRequest standardDeviationAmount(){
        return standardDeviationAmountAs(prefix("standardDeviationOf",OrderPayment.AMOUNT_PROPERTY));
    }

    public OrderPaymentRequest standardDeviationAmountAs(String retName){
        super.standardDeviation(retName, OrderPayment.AMOUNT_PROPERTY);
        return this;
    }
    public OrderPaymentRequest squareRootOfPopulationStandardDeviationAmount(){
        return squareRootOfPopulationStandardDeviationAmountAs(prefix("squareRootOfPopulationStandardDeviationOf",OrderPayment.AMOUNT_PROPERTY));
    }

    public OrderPaymentRequest squareRootOfPopulationStandardDeviationAmountAs(String retName){
        super.squareRootOfPopulationStandardDeviation(retName, OrderPayment.AMOUNT_PROPERTY);
        return this;
    }
    public OrderPaymentRequest sampleVarianceAmount(){
        return sampleVarianceAmountAs(prefix("sampleVarianceOf",OrderPayment.AMOUNT_PROPERTY));
    }

    public OrderPaymentRequest sampleVarianceAmountAs(String retName){
        super.sampleVariance(retName, OrderPayment.AMOUNT_PROPERTY);
        return this;
    }
    public OrderPaymentRequest samplePopulationVarianceAmount(){
        return samplePopulationVarianceAmountAs(prefix("samplePopulationVarianceOf",OrderPayment.AMOUNT_PROPERTY));
    }

    public OrderPaymentRequest samplePopulationVarianceAmountAs(String retName){
        super.samplePopulationVariance(retName, OrderPayment.AMOUNT_PROPERTY);
        return this;
    }
    public OrderPaymentRequest<T> groupByVendingOrderWithDetails(){
       return groupByVendingOrderWithDetails(Q.vendingOrders().unlimited());
    }

    public OrderPaymentRequest<T> groupByVendingOrderWithDetails(VendingOrderRequest subRequest){
       aggregate(OrderPayment.VENDING_ORDER_PROPERTY, subRequest);
       return this;
    }

    public OrderPaymentRequest<T> groupByPaymentMethodWithDetails(){
       return groupByPaymentMethodWithDetails(Q.paymentMethods().unlimited());
    }

    public OrderPaymentRequest<T> groupByPaymentMethodWithDetails(PaymentMethodRequest subRequest){
       aggregate(OrderPayment.PAYMENT_METHOD_PROPERTY, subRequest);
       return this;
    }

    public OrderPaymentRequest<T> groupByStatusWithDetails(){
       return groupByStatusWithDetails(Q.paymentStatuses().unlimited());
    }

    public OrderPaymentRequest<T> groupByStatusWithDetails(PaymentStatusRequest subRequest){
       aggregate(OrderPayment.STATUS_PROPERTY, subRequest);
       return this;
    }





    public OrderPaymentRequest<T> groupById(){
       groupBy(OrderPayment.ID_PROPERTY);
       return this;
    }

    public OrderPaymentRequest<T> groupByIdAs(String retName){
       groupBy(retName, OrderPayment.ID_PROPERTY);
       return this;
    }

    public OrderPaymentRequest<T> groupByIdWithFunction(String retName, AggrFunction function){
       groupBy(retName, OrderPayment.ID_PROPERTY, function);
       return this;
    }
    public OrderPaymentRequest<T> groupByVendingOrderWith(VendingOrderRequest subRequest){
       groupBy(OrderPayment.VENDING_ORDER_PROPERTY, subRequest);
       return this;
    }
    public OrderPaymentRequest<T> groupByVendingOrder(){
       groupBy(OrderPayment.VENDING_ORDER_PROPERTY);
       return this;
    }

    public OrderPaymentRequest<T> groupByVendingOrderAs(String retName){
       groupBy(retName, OrderPayment.VENDING_ORDER_PROPERTY);
       return this;
    }

    public OrderPaymentRequest<T> groupByVendingOrderWithFunction(String retName, AggrFunction function){
       groupBy(retName, OrderPayment.VENDING_ORDER_PROPERTY, function);
       return this;
    }
    public OrderPaymentRequest<T> groupByPaymentMethodWith(PaymentMethodRequest subRequest){
       groupBy(OrderPayment.PAYMENT_METHOD_PROPERTY, subRequest);
       return this;
    }
    public OrderPaymentRequest<T> groupByPaymentMethod(){
       groupBy(OrderPayment.PAYMENT_METHOD_PROPERTY);
       return this;
    }

    public OrderPaymentRequest<T> groupByPaymentMethodAs(String retName){
       groupBy(retName, OrderPayment.PAYMENT_METHOD_PROPERTY);
       return this;
    }

    public OrderPaymentRequest<T> groupByPaymentMethodWithFunction(String retName, AggrFunction function){
       groupBy(retName, OrderPayment.PAYMENT_METHOD_PROPERTY, function);
       return this;
    }
    public OrderPaymentRequest<T> groupByStatusWith(PaymentStatusRequest subRequest){
       groupBy(OrderPayment.STATUS_PROPERTY, subRequest);
       return this;
    }
    public OrderPaymentRequest<T> groupByStatus(){
       groupBy(OrderPayment.STATUS_PROPERTY);
       return this;
    }

    public OrderPaymentRequest<T> groupByStatusAs(String retName){
       groupBy(retName, OrderPayment.STATUS_PROPERTY);
       return this;
    }

    public OrderPaymentRequest<T> groupByStatusWithFunction(String retName, AggrFunction function){
       groupBy(retName, OrderPayment.STATUS_PROPERTY, function);
       return this;
    }

    public OrderPaymentRequest<T> groupByAmount(){
       groupBy(OrderPayment.AMOUNT_PROPERTY);
       return this;
    }

    public OrderPaymentRequest<T> groupByAmountAs(String retName){
       groupBy(retName, OrderPayment.AMOUNT_PROPERTY);
       return this;
    }

    public OrderPaymentRequest<T> groupByAmountWithFunction(String retName, AggrFunction function){
       groupBy(retName, OrderPayment.AMOUNT_PROPERTY, function);
       return this;
    }

    public OrderPaymentRequest<T> groupByPayTime(){
       groupBy(OrderPayment.PAY_TIME_PROPERTY);
       return this;
    }

    public OrderPaymentRequest<T> groupByPayTimeAs(String retName){
       groupBy(retName, OrderPayment.PAY_TIME_PROPERTY);
       return this;
    }

    public OrderPaymentRequest<T> groupByPayTimeWithFunction(String retName, AggrFunction function){
       groupBy(retName, OrderPayment.PAY_TIME_PROPERTY, function);
       return this;
    }

    public OrderPaymentRequest<T> groupByVersion(){
       groupBy(OrderPayment.VERSION_PROPERTY);
       return this;
    }

    public OrderPaymentRequest<T> groupByVersionAs(String retName){
       groupBy(retName, OrderPayment.VERSION_PROPERTY);
       return this;
    }

    public OrderPaymentRequest<T> groupByVersionWithFunction(String retName, AggrFunction function){
       groupBy(retName, OrderPayment.VERSION_PROPERTY, function);
       return this;
    }

    public OrderPaymentRequest<T> withPaymentMethodIsCash(){
       filterByPaymentMethod(com.example.vendingmachineservice.Constants.PAYMENT_METHOD_CASH);
       return this;
    }


    public OrderPaymentRequest<T> withPaymentMethodIsWechatPay(){
       filterByPaymentMethod(com.example.vendingmachineservice.Constants.PAYMENT_METHOD_WECHAT_PAY);
       return this;
    }


    public OrderPaymentRequest<T> withPaymentMethodIsAlipay(){
       filterByPaymentMethod(com.example.vendingmachineservice.Constants.PAYMENT_METHOD_ALIPAY);
       return this;
    }


    public OrderPaymentRequest<T> withStatusIsUnpaid(){
       filterByStatus(com.example.vendingmachineservice.Constants.PAYMENT_STATUS_UNPAID);
       return this;
    }


    public OrderPaymentRequest<T> withStatusIsPaid(){
       filterByStatus(com.example.vendingmachineservice.Constants.PAYMENT_STATUS_PAID);
       return this;
    }


    public OrderPaymentRequest<T> withStatusIsRefunded(){
       filterByStatus(com.example.vendingmachineservice.Constants.PAYMENT_STATUS_REFUNDED);
       return this;
    }




    public OrderPaymentRequest<T> orderByIdAscending(){
       addOrderByAscending(OrderPayment.ID_PROPERTY);
       return this;
    }

    public OrderPaymentRequest<T> orderByIdDescending(){
       addOrderByDescending(OrderPayment.ID_PROPERTY);
       return this;
    }

    public OrderPaymentRequest<T> orderByVendingOrderAscending(){
       addOrderByAscending(OrderPayment.VENDING_ORDER_PROPERTY);
       return this;
    }

    public OrderPaymentRequest<T> orderByVendingOrderDescending(){
       addOrderByDescending(OrderPayment.VENDING_ORDER_PROPERTY);
       return this;
    }

    public OrderPaymentRequest<T> orderByPaymentMethodAscending(){
       addOrderByAscending(OrderPayment.PAYMENT_METHOD_PROPERTY);
       return this;
    }

    public OrderPaymentRequest<T> orderByPaymentMethodDescending(){
       addOrderByDescending(OrderPayment.PAYMENT_METHOD_PROPERTY);
       return this;
    }

    public OrderPaymentRequest<T> orderByStatusAscending(){
       addOrderByAscending(OrderPayment.STATUS_PROPERTY);
       return this;
    }

    public OrderPaymentRequest<T> orderByStatusDescending(){
       addOrderByDescending(OrderPayment.STATUS_PROPERTY);
       return this;
    }

    public OrderPaymentRequest<T> orderByAmountAscending(){
       addOrderByAscending(OrderPayment.AMOUNT_PROPERTY);
       return this;
    }

    public OrderPaymentRequest<T> orderByAmountDescending(){
       addOrderByDescending(OrderPayment.AMOUNT_PROPERTY);
       return this;
    }

    public OrderPaymentRequest<T> orderByPayTimeAscending(){
       addOrderByAscending(OrderPayment.PAY_TIME_PROPERTY);
       return this;
    }

    public OrderPaymentRequest<T> orderByPayTimeDescending(){
       addOrderByDescending(OrderPayment.PAY_TIME_PROPERTY);
       return this;
    }

    public OrderPaymentRequest<T> orderByVersionAscending(){
       addOrderByAscending(OrderPayment.VERSION_PROPERTY);
       return this;
    }

    public OrderPaymentRequest<T> orderByVersionDescending(){
       addOrderByDescending(OrderPayment.VERSION_PROPERTY);
       return this;
    }


    public VendingOrderRequest rollUpToVendingOrder(){
       VendingOrderRequest vendingOrder = Q.vendingOrders().unlimited();
       this.withVendingOrderMatching(vendingOrder)
           .groupByVendingOrderWith(vendingOrder);
       return vendingOrder;
    }

    public PaymentMethodRequest rollUpToPaymentMethod(){
       PaymentMethodRequest paymentMethod = Q.paymentMethods().unlimited();
       this.withPaymentMethodMatching(paymentMethod)
           .groupByPaymentMethodWith(paymentMethod);
       return paymentMethod;
    }

    public PaymentStatusRequest rollUpToStatus(){
       PaymentStatusRequest status = Q.paymentStatuses().unlimited();
       this.withStatusMatching(status)
           .groupByStatusWith(status);
       return status;
    }





   public OrderPaymentRequest<T> facetByVendingOrderAs(String facetName, VendingOrderRequest vendingOrder){
       return facetByVendingOrderAs(facetName, vendingOrder, true);
   }

   public OrderPaymentRequest<T> facetByVendingOrderAs(String facetName, VendingOrderRequest vendingOrder, boolean includeAllFacets){
       addFacet(facetName, OrderPayment.VENDING_ORDER_PROPERTY, vendingOrder, includeAllFacets);
       return this;
   }
   public OrderPaymentRequest<T> facetByPaymentMethodAs(String facetName, PaymentMethodRequest paymentMethod){
       return facetByPaymentMethodAs(facetName, paymentMethod, true);
   }

   public OrderPaymentRequest<T> facetByPaymentMethodAs(String facetName, PaymentMethodRequest paymentMethod, boolean includeAllFacets){
       addFacet(facetName, OrderPayment.PAYMENT_METHOD_PROPERTY, paymentMethod, includeAllFacets);
       return this;
   }
   public OrderPaymentRequest<T> facetByStatusAs(String facetName, PaymentStatusRequest status){
       return facetByStatusAs(facetName, status, true);
   }

   public OrderPaymentRequest<T> facetByStatusAs(String facetName, PaymentStatusRequest status, boolean includeAllFacets){
       addFacet(facetName, OrderPayment.STATUS_PROPERTY, status, includeAllFacets);
       return this;
   }


    /**
     * get topN records
     * @param topN  records number
     */
    public OrderPaymentRequest<T> top(int topN) {
        super.top(topN);
        return this;
    }

    /**
     * get records from offset(inclusive) to offset+size(exclusive)
     * @param offset record offset
     * @param size records number
     */
    public OrderPaymentRequest<T> offset(int offset, int size) {
        super.offset(offset, size);
        return this;
    }

    /**
     * retrieve all records
     */
    public OrderPaymentRequest<T> unlimited() {
        super.unlimited();
        return this;
    }

    /**
     * get records of one page
     * @param pageNumber page number(1-based)
     * @param pageSize page size
     */
    public OrderPaymentRequest<T> page(int pageNumber, int pageSize) {
        int offset = (pageNumber - 1) * pageSize;
        return offset(offset, pageSize);
   }

    /**
     * get records of one page, default page size is 10
     * @param pageNumber page number(1-based)
     */
    public OrderPaymentRequest<T> page(int pageNumber) {
        return page(pageNumber, 10);
   }
}