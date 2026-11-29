
package com.teaql.ordertenantsubqueries.orderline;

import com.teaql.ordertenantsubqueries.Q;
import com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform;
import com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatformRequest;
import com.teaql.ordertenantsubqueries.customerorder.CustomerOrder;
import com.teaql.ordertenantsubqueries.customerorder.CustomerOrderRequest;
import com.teaql.ordertenantsubqueries.lineinspection.LineInspection;
import com.teaql.ordertenantsubqueries.lineinspection.LineInspectionRequest;
import io.teaql.core.AggrFunction;
import io.teaql.core.BaseRequest;
import io.teaql.core.PropertyReference;
import io.teaql.core.SearchCriteria;
import io.teaql.core.SubQuerySearchCriteria;
import io.teaql.core.criteria.Operator;
import io.teaql.core.criteria.TwoOperatorCriteria;
import java.util.Objects;

public class OrderLineRequest<T extends OrderLine> extends BaseRequest<T> {

    /**
     * @deprecated AI agents and business code must use the generated Q facade
     *             instead of constructing request builders directly.
     */
    @Deprecated
    @SuppressWarnings("unchecked")
    public OrderLineRequest(Class<T> returnType){
        this(returnType, () -> (T) new OrderLine());
    }

    protected OrderLineRequest(Class<T> returnType, java.util.function.Supplier<? extends T> factory){
        super(returnType, factory);
        selectId();
        selectVersion();
    }

    public OrderLineRequest<T> comment(String comment){
         super.internalComment(comment);
         return this;
    }

    /** Independent query graph; ordinary roll-up handles remain live. */
    @Override
    @SuppressWarnings("unchecked")
    public OrderLineRequest<T> copy(){
        return (OrderLineRequest<T>) super.copy();
    }

    @Override
    @SuppressWarnings("unchecked")
    protected io.teaql.core.BaseRequest<T> internalCopyTarget(){
        return new OrderLineRequest<>((Class<T>) returnType(), this::internalNewEntity);
    }

    // purpose() 继承自 BaseRequest，返回 ExecutableRequest（终结方法）

    public OrderLineRequest<T> returnType(Class<? extends T> returnType){
        super.setReturnType(returnType);
        return this;
    }

    public OrderLineRequest<T> enableAggregationCache(long cacheExpiredMillis){
        super.enableAggregationCache();
        super.aggregateCacheTime(cacheExpiredMillis);
        return this;
    }

    public OrderLineRequest<T> enableAggregationCache(){
        return enableAggregationCache(0l);
    }


    public OrderLineRequest<T> propagateAggregationCache(long cacheExpiredMillis){
        super.propagateAggregationCache(cacheExpiredMillis);
        return this;
    }

    /**
     * Accept best-effort stateful seek optimization for browsing consecutive pages.
     * Do not use this for business processing that must visit every row exactly once.
     */
    public OrderLineRequest<T> optimizeForContinuousPageFetch(){
        super.optimizeForContinuousPageFetch();
        return this;
    }

    public OrderLineRequest<T> optimizeForContinuousPageFetch(String namespace, int ttlSeconds){
        super.optimizeForContinuousPageFetch(namespace, ttlSeconds);
        return this;
    }

    public OrderLineRequest<T> optimizePaginationWithIdSet(){
        super.optimizePaginationWithIdSet();
        return this;
    }

    public OrderLineRequest<T> optimizePaginationWithIdSet(
            String namespace, int ttlSeconds, int maxIds){
        super.optimizePaginationWithIdSet(namespace, ttlSeconds, maxIds);
        return this;
    }

    public OrderLineRequest<T> topNProbeParentThreshold(int threshold){
        super.topNProbeParentThreshold(threshold);
        return this;
    }

    public OrderLineRequest<T> appendSearchCriteria(SearchCriteria searchCriteria){
        return (OrderLineRequest<T>)super.appendSearchCriteria(searchCriteria);
    }

    public OrderLineRequest<T> filter(String property1, Operator operator, String property2){
        return appendSearchCriteria(new TwoOperatorCriteria(operator, new PropertyReference(property1), new PropertyReference(property2)));
    }


    public OrderLineRequest<T> matchingAnyOf(OrderLineRequest orderLine){
        super.internalMatchAny(orderLine);
        return this;
    }

    public OrderLineRequest<T> matchingIdsOf(OrderLineRequest<?> request){
        Objects.requireNonNull(request, "matching request");
        return appendSearchCriteria(new SubQuerySearchCriteria(
                OrderLine.ID_PROPERTY, request, OrderLine.ID_PROPERTY));
    }

    public OrderLineRequest<T> enhanceChildrenIfNeeded(){
        return this;
    }

    public OrderLineRequest<T> withDeletedRows(){
        super.withDeletedRows();
        return this;
    }

    public OrderLineRequest<T> deletedRowsOnly(){
        super.deletedRowsOnly();
        return this;
    }

    public OrderLineRequest<T> selectSelf(){
        super.selectSelf();
        return selectId().selectSku().selectCustomerOrderIdOnly().selectCommercePlatformIdOnly().selectVersion();
    }

    public OrderLineRequest<T> selectSelfFields(){
        return selectSelf();
    }

    public OrderLineRequest<T> selectSelfWithoutParent(){
        selectId();
        selectVersion();
        selectProperty(OrderLine.ID_PROPERTY);
        selectProperty(OrderLine.SKU_PROPERTY);
        selectProperty(OrderLine.CUSTOMER_ORDER_PROPERTY);
        selectProperty(OrderLine.COMMERCE_PLATFORM_PROPERTY);
        selectProperty(OrderLine.VERSION_PROPERTY);
        return this;
    }

    public OrderLineRequest<T> selectAll(){
        super.selectAll();
        return selectId().selectSku().selectCustomerOrder().selectCommercePlatform().selectVersion();
    }

    public OrderLineRequest<T> selectChildren(){
        super.selectAny();
        selectLineInspectionList();
        return selectId().selectSku().selectCustomerOrder().selectCommercePlatform().selectVersion();
    }


    public OrderLineRequest<T> selectId(){
       selectProperty(OrderLine.ID_PROPERTY);
       return this;
    }

    /**
     * fill the id with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  id) to fetch id property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public OrderLineRequest<T> unselectId(){
       unselectProperty(OrderLine.ID_PROPERTY);
       return this;
    }
    public OrderLineRequest<T> selectSku(){
       selectProperty(OrderLine.SKU_PROPERTY);
       return this;
    }

    /**
     * fill the sku with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  sku) to fetch sku property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public OrderLineRequest<T> unselectSku(){
       unselectProperty(OrderLine.SKU_PROPERTY);
       return this;
    }
    public OrderLineRequest<T> selectCustomerOrderIdOnly(){
       selectProperty(OrderLine.CUSTOMER_ORDER_PROPERTY);
       return this;
    }

    public OrderLineRequest<T> selectCustomerOrder(){
        return selectCustomerOrderWith(Q.customerOrders().unlimited().selectSelf());
    }

    public OrderLineRequest<T> selectCustomerOrderWith(CustomerOrderRequest customerOrder){
       selectProperty(OrderLine.CUSTOMER_ORDER_PROPERTY);
       enhanceRelation(OrderLine.CUSTOMER_ORDER_PROPERTY, customerOrder,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectCustomerOrderWith", null, OrderLine.CUSTOMER_ORDER_PROPERTY));
       return this;
    }

    public OrderLineRequest<T> unselectCustomerOrder(){
       unselectProperty(OrderLine.CUSTOMER_ORDER_PROPERTY);
       return this;
    }
    public OrderLineRequest<T> selectCommercePlatformIdOnly(){
       selectProperty(OrderLine.COMMERCE_PLATFORM_PROPERTY);
       return this;
    }

    public OrderLineRequest<T> selectCommercePlatform(){
        return selectCommercePlatformWith(Q.commercePlatforms().unlimited().selectSelf());
    }

    public OrderLineRequest<T> selectCommercePlatformWith(CommercePlatformRequest commercePlatform){
       selectProperty(OrderLine.COMMERCE_PLATFORM_PROPERTY);
       enhanceRelation(OrderLine.COMMERCE_PLATFORM_PROPERTY, commercePlatform,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectCommercePlatformWith", null, OrderLine.COMMERCE_PLATFORM_PROPERTY));
       return this;
    }

    public OrderLineRequest<T> unselectCommercePlatform(){
       unselectProperty(OrderLine.COMMERCE_PLATFORM_PROPERTY);
       return this;
    }
    public OrderLineRequest<T> selectVersion(){
       selectProperty(OrderLine.VERSION_PROPERTY);
       return this;
    }

    /**
     * fill the version with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  version) to fetch version property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public OrderLineRequest<T> unselectVersion(){
       unselectProperty(OrderLine.VERSION_PROPERTY);
       return this;
    }
    public OrderLineRequest<T> selectLineInspectionList(){
       return selectLineInspectionListWith(Q.lineInspections().selectSelf());
    }

    public OrderLineRequest<T> selectLineInspectionListWith(LineInspectionRequest lineInspectionList){
       enhanceRelation(OrderLine.LINE_INSPECTION_LIST_PROPERTY, lineInspectionList,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectLineInspectionListWith", null, OrderLine.LINE_INSPECTION_LIST_PROPERTY));
       return this;
    }

    public OrderLineRequest<T> withId(Operator operator, Object... values){
       return appendSearchCriteria(createIdCriteria(operator, values));
    }

    public SearchCriteria createIdCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(OrderLine.ID_PROPERTY, operator, values);
    }

    public OrderLineRequest<T> withIdIsNot(Long id){
       return withId(Operator.NOT_EQUAL, id);
    }

    public OrderLineRequest<T> withIdIn(Long... id){
       return withId(Operator.IN, (Object[])id);
    }

    public OrderLineRequest<T> withIdNotIn(Long... id){
       return withId(Operator.NOT_IN, (Object[])id);
    }
    public OrderLineRequest<T> withIdIs(Long id){
       return withId(Operator.EQUAL, id);
    }



    public OrderLineRequest<T> filterBySku(String... sku){
      if (sku == null || sku.length == 0) {
        throw new IllegalArgumentException("filterBySku parameter sku cannot be empty");
      }
      return appendSearchCriteria(createSkuCriteria(Operator.EQUAL, (Object[])sku));
    }

    public OrderLineRequest<T> withSku(Operator operator, Object... values){
       return appendSearchCriteria(createSkuCriteria(operator, values));
    }

    public OrderLineRequest<T> withSkuIsUnknown(){
       return withSku(Operator.IS_NULL);
    }

    public OrderLineRequest<T> withSkuIsKnown(){
       return withSku(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createSkuCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(OrderLine.SKU_PROPERTY, operator, values);
    }

    public OrderLineRequest<T> withSkuIsNot(String sku){
       return withSku(Operator.NOT_EQUAL, sku);
    }

    public OrderLineRequest<T> withSkuIn(String... sku){
       return withSku(Operator.IN, (Object[])sku);
    }

    public OrderLineRequest<T> withSkuNotIn(String... sku){
       return withSku(Operator.NOT_IN, (Object[])sku);
    }
    public OrderLineRequest<T> withSkuGreaterThan(String sku){
       return withSku(Operator.GREATER_THAN, sku);
    }

    public OrderLineRequest<T> withSkuGreaterThanOrEqualTo(String sku){
       return withSku(Operator.GREATER_THAN_OR_EQUAL, sku);
    }

    public OrderLineRequest<T> withSkuLessThan(String sku){
       return withSku(Operator.LESS_THAN, sku);
    }

    public OrderLineRequest<T> withSkuLessThanOrEqualTo(String sku){
       return withSku(Operator.LESS_THAN_OR_EQUAL, sku);
    }

    public OrderLineRequest<T> withSkuBetween(String startOfSku, String endOfSku){
       return withSku(Operator.BETWEEN, startOfSku, endOfSku);
    }
    public OrderLineRequest<T> withSkuStartingWith(String sku){
       return withSku(Operator.BEGIN_WITH, sku);
    }
    public OrderLineRequest<T> withSkuContaining(String sku){
       return withSku(Operator.CONTAIN, sku);
    }

    public OrderLineRequest<T> withSkuNotContaining(String sku){
       return withSku(Operator.NOT_CONTAIN, sku);
    }

    public OrderLineRequest<T> withSkuNotStartingWith(String sku){
       return withSku(Operator.NOT_BEGIN_WITH, sku);
    }

    public OrderLineRequest<T> withSkuEndingWith(String sku){
       return withSku(Operator.END_WITH, sku);
    }

    public OrderLineRequest<T> withSkuNotEndingWith(String sku){
       return withSku(Operator.NOT_END_WITH, sku);
    }

    public OrderLineRequest<T> withSkuIs(String sku){
       return withSku(Operator.EQUAL, sku);
    }

    public OrderLineRequest<T> withSkuSoundingLike(String sku){
       return withSku(Operator.SOUNDS_LIKE, sku);
    }



    public OrderLineRequest<T> filterByCustomerOrder(CustomerOrder... customerOrder){
      if (customerOrder == null || customerOrder.length == 0) {
        throw new IllegalArgumentException("filterByCustomerOrder parameter customerOrder cannot be empty");
      }
      return appendSearchCriteria(createCustomerOrderCriteria(Operator.EQUAL, (Object[])customerOrder));
    }

    public OrderLineRequest<T> withCustomerOrder(Operator operator, Object... values){
       return appendSearchCriteria(createCustomerOrderCriteria(operator, values));
    }

    public OrderLineRequest<T> withCustomerOrderIsUnknown(){
       return withCustomerOrder(Operator.IS_NULL);
    }

    public OrderLineRequest<T> withCustomerOrderIsKnown(){
       return withCustomerOrder(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createCustomerOrderCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(OrderLine.CUSTOMER_ORDER_PROPERTY, operator, values);
    }

    public OrderLineRequest<T> filterByCustomerOrder(Long customerOrder){
      if(customerOrder == null){
         return this;
      }
      return withCustomerOrder(Operator.EQUAL, customerOrder);
    }
    public OrderLineRequest<T> withCustomerOrderMatching(CustomerOrderRequest customerOrder){
       return appendSearchCriteria(new SubQuerySearchCriteria(OrderLine.CUSTOMER_ORDER_PROPERTY, customerOrder, CustomerOrder.ID_PROPERTY));
    }

    public OrderLineRequest<T> withoutCustomerOrderMatching(CustomerOrderRequest customerOrder){
       return appendSearchCriteria(SearchCriteria.not(
           new SubQuerySearchCriteria(OrderLine.CUSTOMER_ORDER_PROPERTY, customerOrder, CustomerOrder.ID_PROPERTY)));
    }

    public OrderLineRequest<T> filterByCommercePlatform(CommercePlatform... commercePlatform){
      if (commercePlatform == null || commercePlatform.length == 0) {
        throw new IllegalArgumentException("filterByCommercePlatform parameter commercePlatform cannot be empty");
      }
      return appendSearchCriteria(createCommercePlatformCriteria(Operator.EQUAL, (Object[])commercePlatform));
    }

    public OrderLineRequest<T> withCommercePlatform(Operator operator, Object... values){
       return appendSearchCriteria(createCommercePlatformCriteria(operator, values));
    }

    public OrderLineRequest<T> withCommercePlatformIsUnknown(){
       return withCommercePlatform(Operator.IS_NULL);
    }

    public OrderLineRequest<T> withCommercePlatformIsKnown(){
       return withCommercePlatform(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createCommercePlatformCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(OrderLine.COMMERCE_PLATFORM_PROPERTY, operator, values);
    }

    public OrderLineRequest<T> filterByCommercePlatform(Long commercePlatform){
      if(commercePlatform == null){
         return this;
      }
      return withCommercePlatform(Operator.EQUAL, commercePlatform);
    }
    public OrderLineRequest<T> withCommercePlatformMatching(CommercePlatformRequest commercePlatform){
       return appendSearchCriteria(new SubQuerySearchCriteria(OrderLine.COMMERCE_PLATFORM_PROPERTY, commercePlatform, CommercePlatform.ID_PROPERTY));
    }

    public OrderLineRequest<T> withoutCommercePlatformMatching(CommercePlatformRequest commercePlatform){
       return appendSearchCriteria(SearchCriteria.not(
           new SubQuerySearchCriteria(OrderLine.COMMERCE_PLATFORM_PROPERTY, commercePlatform, CommercePlatform.ID_PROPERTY)));
    }

    public OrderLineRequest<T> filterByVersion(Long... version){
      if (version == null || version.length == 0) {
        throw new IllegalArgumentException("filterByVersion parameter version cannot be empty");
      }
      return appendSearchCriteria(createVersionCriteria(Operator.EQUAL, (Object[])version));
    }

    public OrderLineRequest<T> withVersion(Operator operator, Object... values){
       return appendSearchCriteria(createVersionCriteria(operator, values));
    }

    public OrderLineRequest<T> withVersionIsUnknown(){
       return withVersion(Operator.IS_NULL);
    }

    public OrderLineRequest<T> withVersionIsKnown(){
       return withVersion(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createVersionCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(OrderLine.VERSION_PROPERTY, operator, values);
    }

    public OrderLineRequest<T> withVersionIs(Long version){
       return withVersion(Operator.EQUAL, version);
    }

    public OrderLineRequest<T> withVersionIsNot(Long version){
       return withVersion(Operator.NOT_EQUAL, version);
    }

    public OrderLineRequest<T> withVersionIn(Long... version){
       return withVersion(Operator.IN, (Object[])version);
    }

    public OrderLineRequest<T> withVersionNotIn(Long... version){
       return withVersion(Operator.NOT_IN, (Object[])version);
    }
    public OrderLineRequest<T> withVersionGreaterThan(Long version){
       return withVersion(Operator.GREATER_THAN, version);
    }

    public OrderLineRequest<T> withVersionGreaterThanOrEqualTo(Long version){
       return withVersion(Operator.GREATER_THAN_OR_EQUAL, version);
    }

    public OrderLineRequest<T> withVersionLessThan(Long version){
       return withVersion(Operator.LESS_THAN, version);
    }

    public OrderLineRequest<T> withVersionLessThanOrEqualTo(Long version){
       return withVersion(Operator.LESS_THAN_OR_EQUAL, version);
    }

    public OrderLineRequest<T> withVersionBetween(Long startOfVersion, Long endOfVersion){
       return withVersion(Operator.BETWEEN, startOfVersion, endOfVersion);
    }


    public OrderLineRequest<T> withLineInspectionListMatching(LineInspectionRequest lineInspectionRequest){
        return appendSearchCriteria(new SubQuerySearchCriteria(OrderLine.ID_PROPERTY, lineInspectionRequest, LineInspection.ORDER_LINE_PROPERTY));
    }

    public OrderLineRequest<T> withoutLineInspectionListMatching(LineInspectionRequest lineInspectionRequest){
        return appendSearchCriteria(SearchCriteria.not(new SubQuerySearchCriteria(OrderLine.ID_PROPERTY, lineInspectionRequest, LineInspection.ORDER_LINE_PROPERTY)));
    }

    public OrderLineRequest<T> haveLineInspections(){
        return withLineInspectionListMatching(Q.lineInspections().unlimited());
    }

    public OrderLineRequest<T> haveNoLineInspections(){
        return withoutLineInspectionListMatching(Q.lineInspections().unlimited());
    }

    public OrderLineRequest<T> count(){
        super.count();
        setPageCountOperation(io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.NAMED_COUNT, "count", null, null));
        return this;
    }
    public OrderLineRequest<T> countAs(String retName){
        super.count(retName);
        setPageCountOperation(io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.NAMED_COUNT, "countAs", retName, null));
        return this;
    }
    public OrderLineRequest<T> groupByCustomerOrderWithDetails(){
       return groupByCustomerOrderWithDetails(Q.customerOrders().unlimited());
    }

    public OrderLineRequest<T> groupByCustomerOrderWithDetails(CustomerOrderRequest subRequest){
       aggregate(OrderLine.CUSTOMER_ORDER_PROPERTY, subRequest);
       return this;
    }

    public OrderLineRequest<T> groupByCommercePlatformWithDetails(){
       return groupByCommercePlatformWithDetails(Q.commercePlatforms().unlimited());
    }

    public OrderLineRequest<T> groupByCommercePlatformWithDetails(CommercePlatformRequest subRequest){
       aggregate(OrderLine.COMMERCE_PLATFORM_PROPERTY, subRequest);
       return this;
    }


    public OrderLineRequest<T> countDistinctId(){
        return countDistinctIdAs("id_distinct_count");
    }

    public OrderLineRequest<T> countDistinctIdAs(String alias){
        super.countDistinctProperty(alias, OrderLine.ID_PROPERTY);
        return this;
    }
    public OrderLineRequest<T> countDistinctSku(){
        return countDistinctSkuAs("sku_distinct_count");
    }

    public OrderLineRequest<T> countDistinctSkuAs(String alias){
        super.countDistinctProperty(alias, OrderLine.SKU_PROPERTY);
        return this;
    }
    public OrderLineRequest<T> countDistinctCustomerOrder(){
        return countDistinctCustomerOrderAs("customer_order_distinct_count");
    }

    public OrderLineRequest<T> countDistinctCustomerOrderAs(String alias){
        super.countDistinctProperty(alias, OrderLine.CUSTOMER_ORDER_PROPERTY);
        return this;
    }
    public OrderLineRequest<T> countDistinctCommercePlatform(){
        return countDistinctCommercePlatformAs("commerce_platform_distinct_count");
    }

    public OrderLineRequest<T> countDistinctCommercePlatformAs(String alias){
        super.countDistinctProperty(alias, OrderLine.COMMERCE_PLATFORM_PROPERTY);
        return this;
    }
    public OrderLineRequest<T> countDistinctVersion(){
        return countDistinctVersionAs("version_distinct_count");
    }

    public OrderLineRequest<T> countDistinctVersionAs(String alias){
        super.countDistinctProperty(alias, OrderLine.VERSION_PROPERTY);
        return this;
    }
    public OrderLineRequest<T> groupByLineInspectionsWithDetails(LineInspectionRequest subRequest){
       aggregate(OrderLine.LINE_INSPECTION_LIST_PROPERTY, subRequest);
       return this;
    }

    public OrderLineRequest<T> groupById(){
       groupBy(OrderLine.ID_PROPERTY);
       return this;
    }

    public OrderLineRequest<T> groupByIdAs(String retName){
       groupBy(retName, OrderLine.ID_PROPERTY);
       return this;
    }

    public OrderLineRequest<T> groupByIdWithFunction(String retName, AggrFunction function){
       groupBy(retName, OrderLine.ID_PROPERTY, function);
       return this;
    }

    public OrderLineRequest<T> groupBySku(){
       groupBy(OrderLine.SKU_PROPERTY);
       return this;
    }

    public OrderLineRequest<T> groupBySkuAs(String retName){
       groupBy(retName, OrderLine.SKU_PROPERTY);
       return this;
    }

    public OrderLineRequest<T> groupBySkuWithFunction(String retName, AggrFunction function){
       groupBy(retName, OrderLine.SKU_PROPERTY, function);
       return this;
    }
    public OrderLineRequest<T> groupByCustomerOrderWith(CustomerOrderRequest subRequest){
       groupBy(OrderLine.CUSTOMER_ORDER_PROPERTY, subRequest,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "groupByCustomerOrderWith", null, "customer_order"));
       return this;
    }
    public OrderLineRequest<T> groupByCustomerOrder(){
       groupBy(OrderLine.CUSTOMER_ORDER_PROPERTY);
       return this;
    }

    public OrderLineRequest<T> groupByCustomerOrderAs(String retName){
       groupBy(retName, OrderLine.CUSTOMER_ORDER_PROPERTY);
       return this;
    }

    public OrderLineRequest<T> groupByCustomerOrderWithFunction(String retName, AggrFunction function){
       groupBy(retName, OrderLine.CUSTOMER_ORDER_PROPERTY, function);
       return this;
    }
    public OrderLineRequest<T> groupByCommercePlatformWith(CommercePlatformRequest subRequest){
       groupBy(OrderLine.COMMERCE_PLATFORM_PROPERTY, subRequest,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "groupByCommercePlatformWith", null, "commerce_platform"));
       return this;
    }
    public OrderLineRequest<T> groupByCommercePlatform(){
       groupBy(OrderLine.COMMERCE_PLATFORM_PROPERTY);
       return this;
    }

    public OrderLineRequest<T> groupByCommercePlatformAs(String retName){
       groupBy(retName, OrderLine.COMMERCE_PLATFORM_PROPERTY);
       return this;
    }

    public OrderLineRequest<T> groupByCommercePlatformWithFunction(String retName, AggrFunction function){
       groupBy(retName, OrderLine.COMMERCE_PLATFORM_PROPERTY, function);
       return this;
    }

    public OrderLineRequest<T> groupByVersion(){
       groupBy(OrderLine.VERSION_PROPERTY);
       return this;
    }

    public OrderLineRequest<T> groupByVersionAs(String retName){
       groupBy(retName, OrderLine.VERSION_PROPERTY);
       return this;
    }

    public OrderLineRequest<T> groupByVersionWithFunction(String retName, AggrFunction function){
       groupBy(retName, OrderLine.VERSION_PROPERTY, function);
       return this;
    }



    public OrderLineRequest<T> orderByIdAscending(){
       addOrderByAscending(OrderLine.ID_PROPERTY);
       return this;
    }

    public OrderLineRequest<T> orderByIdDescending(){
       addOrderByDescending(OrderLine.ID_PROPERTY);
       return this;
    }

    public OrderLineRequest<T> orderBySkuAscending(){
       addOrderByAscending(OrderLine.SKU_PROPERTY);
       return this;
    }

    public OrderLineRequest<T> orderBySkuDescending(){
       addOrderByDescending(OrderLine.SKU_PROPERTY);
       return this;
    }
    public OrderLineRequest<T> orderBySkuAscendingUsingGBK(){
       addOrderByAscendingUsingGBK(OrderLine.SKU_PROPERTY);
       return this;
    }

    public OrderLineRequest<T> orderBySkuDescendingUsingGBK(){
       addOrderByDescendingUsingGBK(OrderLine.SKU_PROPERTY);
       return this;
    }
    public OrderLineRequest<T> orderByCustomerOrderAscending(){
       addOrderByAscending(OrderLine.CUSTOMER_ORDER_PROPERTY);
       return this;
    }

    public OrderLineRequest<T> orderByCustomerOrderDescending(){
       addOrderByDescending(OrderLine.CUSTOMER_ORDER_PROPERTY);
       return this;
    }

    public OrderLineRequest<T> orderByCommercePlatformAscending(){
       addOrderByAscending(OrderLine.COMMERCE_PLATFORM_PROPERTY);
       return this;
    }

    public OrderLineRequest<T> orderByCommercePlatformDescending(){
       addOrderByDescending(OrderLine.COMMERCE_PLATFORM_PROPERTY);
       return this;
    }

    public OrderLineRequest<T> orderByVersionAscending(){
       addOrderByAscending(OrderLine.VERSION_PROPERTY);
       return this;
    }

    public OrderLineRequest<T> orderByVersionDescending(){
       addOrderByDescending(OrderLine.VERSION_PROPERTY);
       return this;
    }


    public OrderLineRequest<T> statsFromLineInspectionsAs(String name, LineInspectionRequest subRequest){
       return statsFromLineInspectionsAs(name, subRequest, false);
    }

    public OrderLineRequest<T> statsFromLineInspectionsAs(String name, LineInspectionRequest subRequest, boolean singleResult){
       addRelationAggregate(name, subRequest, LineInspection.ORDER_LINE_PROPERTY, singleResult,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "statsFromLineInspectionsAs", name, OrderLine.LINE_INSPECTION_LIST_PROPERTY));
       return this;
    }

    public OrderLineRequest<T> statsFromLineInspections(LineInspectionRequest subRequest){
       return statsFromLineInspectionsAs(REFINEMENTS, subRequest);
    }
    public CustomerOrderRequest rollUpToCustomerOrder(){
       CustomerOrderRequest customerOrder = Q.customerOrders().unlimited();
       this.internalRollUpTo("customer_order", customerOrder,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "rollUpToCustomerOrder", null, "customer_order"));
       return customerOrder;
    }

    public CommercePlatformRequest rollUpToCommercePlatform(){
       CommercePlatformRequest commercePlatform = Q.commercePlatforms().unlimited();
       this.internalRollUpTo("commerce_platform", commercePlatform,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "rollUpToCommercePlatform", null, "commerce_platform"));
       return commercePlatform;
    }


    public OrderLineRequest<T> countLineInspections(){
        addRelationCount("Count", Q.lineInspections().unlimited(), LineInspection.ORDER_LINE_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countLineInspections", null, OrderLine.LINE_INSPECTION_LIST_PROPERTY));
        return this;
    }

    public OrderLineRequest<T> countLineInspectionsAs(String name){
        addRelationCount(name, Q.lineInspections().unlimited(), LineInspection.ORDER_LINE_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countLineInspectionsAs", name, OrderLine.LINE_INSPECTION_LIST_PROPERTY));
        return this;
    }

    public OrderLineRequest<T> countLineInspectionsWith(String name, LineInspectionRequest subRequest){
        addRelationCount(name, subRequest, LineInspection.ORDER_LINE_PROPERTY,
            io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_COUNT, "countLineInspectionsWith", name, OrderLine.LINE_INSPECTION_LIST_PROPERTY));
        return this;
    }

   public OrderLineRequest<T> facetByCustomerOrderAs(String facetName, CustomerOrderRequest customerOrder){
       return facetByCustomerOrderAs(facetName, customerOrder, true);
   }

   public OrderLineRequest<T> facetByCustomerOrderAs(String facetName, CustomerOrderRequest customerOrder, boolean includeAllFacets){
       addFacet(facetName, OrderLine.CUSTOMER_ORDER_PROPERTY, customerOrder, includeAllFacets,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.FACET, "facetByCustomerOrderAs", facetName, OrderLine.CUSTOMER_ORDER_PROPERTY));
       return this;
   }
   public OrderLineRequest<T> facetByCommercePlatformAs(String facetName, CommercePlatformRequest commercePlatform){
       return facetByCommercePlatformAs(facetName, commercePlatform, true);
   }

   public OrderLineRequest<T> facetByCommercePlatformAs(String facetName, CommercePlatformRequest commercePlatform, boolean includeAllFacets){
       addFacet(facetName, OrderLine.COMMERCE_PLATFORM_PROPERTY, commercePlatform, includeAllFacets,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.FACET, "facetByCommercePlatformAs", facetName, OrderLine.COMMERCE_PLATFORM_PROPERTY));
       return this;
   }


    /**
     * get topN records
     * @param topN  records number
     */
    public OrderLineRequest<T> top(int topN) {
        super.top(topN);
        return this;
    }

    /** Cross-runtime bounded-query alias. */
    public OrderLineRequest<T> limit(int limit) {
        return top(limit);
    }

    /**
     * get records from offset(inclusive) to offset+size(exclusive)
     * @param offset record offset
     * @param size records number
     */
    public OrderLineRequest<T> offset(int offset, int size) {
        super.offset(offset, size);
        return this;
    }

    /**
     * retrieve all records
     */
    public OrderLineRequest<T> unlimited() {
        super.unlimited();
        return this;
    }

    /**
     * get records of one page
     * @param pageNumber page number(1-based)
     * @param pageSize page size
     */
    public OrderLineRequest<T> page(int pageNumber, int pageSize) {
        int offset = (pageNumber - 1) * pageSize;
        return offset(offset, pageSize);
   }

    /**
     * get records of one page, default page size is 10
     * @param pageNumber page number(1-based)
     */
    public OrderLineRequest<T> page(int pageNumber) {
        return page(pageNumber, 10);
   }
}