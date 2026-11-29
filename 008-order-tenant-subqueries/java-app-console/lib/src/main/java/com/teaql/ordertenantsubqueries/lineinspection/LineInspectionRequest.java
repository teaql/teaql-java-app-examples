
package com.teaql.ordertenantsubqueries.lineinspection;

import com.teaql.ordertenantsubqueries.Q;
import com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform;
import com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatformRequest;
import com.teaql.ordertenantsubqueries.orderline.OrderLine;
import com.teaql.ordertenantsubqueries.orderline.OrderLineRequest;
import io.teaql.core.AggrFunction;
import io.teaql.core.BaseRequest;
import io.teaql.core.PropertyReference;
import io.teaql.core.SearchCriteria;
import io.teaql.core.SubQuerySearchCriteria;
import io.teaql.core.criteria.Operator;
import io.teaql.core.criteria.TwoOperatorCriteria;
import java.util.Objects;

public class LineInspectionRequest<T extends LineInspection> extends BaseRequest<T> {

    /**
     * @deprecated AI agents and business code must use the generated Q facade
     *             instead of constructing request builders directly.
     */
    @Deprecated
    @SuppressWarnings("unchecked")
    public LineInspectionRequest(Class<T> returnType){
        this(returnType, () -> (T) new LineInspection());
    }

    protected LineInspectionRequest(Class<T> returnType, java.util.function.Supplier<? extends T> factory){
        super(returnType, factory);
        selectId();
        selectVersion();
    }

    public LineInspectionRequest<T> comment(String comment){
         super.internalComment(comment);
         return this;
    }

    /** Independent query graph; ordinary roll-up handles remain live. */
    @Override
    @SuppressWarnings("unchecked")
    public LineInspectionRequest<T> copy(){
        return (LineInspectionRequest<T>) super.copy();
    }

    @Override
    @SuppressWarnings("unchecked")
    protected io.teaql.core.BaseRequest<T> internalCopyTarget(){
        return new LineInspectionRequest<>((Class<T>) returnType(), this::internalNewEntity);
    }

    // purpose() 继承自 BaseRequest，返回 ExecutableRequest（终结方法）

    public LineInspectionRequest<T> returnType(Class<? extends T> returnType){
        super.setReturnType(returnType);
        return this;
    }

    public LineInspectionRequest<T> enableAggregationCache(long cacheExpiredMillis){
        super.enableAggregationCache();
        super.aggregateCacheTime(cacheExpiredMillis);
        return this;
    }

    public LineInspectionRequest<T> enableAggregationCache(){
        return enableAggregationCache(0l);
    }


    public LineInspectionRequest<T> propagateAggregationCache(long cacheExpiredMillis){
        super.propagateAggregationCache(cacheExpiredMillis);
        return this;
    }

    /**
     * Accept best-effort stateful seek optimization for browsing consecutive pages.
     * Do not use this for business processing that must visit every row exactly once.
     */
    public LineInspectionRequest<T> optimizeForContinuousPageFetch(){
        super.optimizeForContinuousPageFetch();
        return this;
    }

    public LineInspectionRequest<T> optimizeForContinuousPageFetch(String namespace, int ttlSeconds){
        super.optimizeForContinuousPageFetch(namespace, ttlSeconds);
        return this;
    }

    public LineInspectionRequest<T> optimizePaginationWithIdSet(){
        super.optimizePaginationWithIdSet();
        return this;
    }

    public LineInspectionRequest<T> optimizePaginationWithIdSet(
            String namespace, int ttlSeconds, int maxIds){
        super.optimizePaginationWithIdSet(namespace, ttlSeconds, maxIds);
        return this;
    }

    public LineInspectionRequest<T> topNProbeParentThreshold(int threshold){
        super.topNProbeParentThreshold(threshold);
        return this;
    }

    public LineInspectionRequest<T> appendSearchCriteria(SearchCriteria searchCriteria){
        return (LineInspectionRequest<T>)super.appendSearchCriteria(searchCriteria);
    }

    public LineInspectionRequest<T> filter(String property1, Operator operator, String property2){
        return appendSearchCriteria(new TwoOperatorCriteria(operator, new PropertyReference(property1), new PropertyReference(property2)));
    }


    public LineInspectionRequest<T> matchingAnyOf(LineInspectionRequest lineInspection){
        super.internalMatchAny(lineInspection);
        return this;
    }

    public LineInspectionRequest<T> matchingIdsOf(LineInspectionRequest<?> request){
        Objects.requireNonNull(request, "matching request");
        return appendSearchCriteria(new SubQuerySearchCriteria(
                LineInspection.ID_PROPERTY, request, LineInspection.ID_PROPERTY));
    }

    public LineInspectionRequest<T> enhanceChildrenIfNeeded(){
        return this;
    }

    public LineInspectionRequest<T> withDeletedRows(){
        super.withDeletedRows();
        return this;
    }

    public LineInspectionRequest<T> deletedRowsOnly(){
        super.deletedRowsOnly();
        return this;
    }

    public LineInspectionRequest<T> selectSelf(){
        super.selectSelf();
        return selectId().selectResultCode().selectOrderLineIdOnly().selectCommercePlatformIdOnly().selectVersion();
    }

    public LineInspectionRequest<T> selectSelfFields(){
        return selectSelf();
    }

    public LineInspectionRequest<T> selectSelfWithoutParent(){
        selectId();
        selectVersion();
        selectProperty(LineInspection.ID_PROPERTY);
        selectProperty(LineInspection.RESULT_CODE_PROPERTY);
        selectProperty(LineInspection.ORDER_LINE_PROPERTY);
        selectProperty(LineInspection.COMMERCE_PLATFORM_PROPERTY);
        selectProperty(LineInspection.VERSION_PROPERTY);
        return this;
    }

    public LineInspectionRequest<T> selectAll(){
        super.selectAll();
        return selectId().selectResultCode().selectOrderLine().selectCommercePlatform().selectVersion();
    }

    public LineInspectionRequest<T> selectChildren(){
        super.selectAny();
        return selectId().selectResultCode().selectOrderLine().selectCommercePlatform().selectVersion();
    }


    public LineInspectionRequest<T> selectId(){
       selectProperty(LineInspection.ID_PROPERTY);
       return this;
    }

    /**
     * fill the id with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  id) to fetch id property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public LineInspectionRequest<T> unselectId(){
       unselectProperty(LineInspection.ID_PROPERTY);
       return this;
    }
    public LineInspectionRequest<T> selectResultCode(){
       selectProperty(LineInspection.RESULT_CODE_PROPERTY);
       return this;
    }

    /**
     * fill the resultCode with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  resultCode) to fetch resultCode property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public LineInspectionRequest<T> unselectResultCode(){
       unselectProperty(LineInspection.RESULT_CODE_PROPERTY);
       return this;
    }
    public LineInspectionRequest<T> selectOrderLineIdOnly(){
       selectProperty(LineInspection.ORDER_LINE_PROPERTY);
       return this;
    }

    public LineInspectionRequest<T> selectOrderLine(){
        return selectOrderLineWith(Q.orderLines().unlimited().selectSelf());
    }

    public LineInspectionRequest<T> selectOrderLineWith(OrderLineRequest orderLine){
       selectProperty(LineInspection.ORDER_LINE_PROPERTY);
       enhanceRelation(LineInspection.ORDER_LINE_PROPERTY, orderLine,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectOrderLineWith", null, LineInspection.ORDER_LINE_PROPERTY));
       return this;
    }

    public LineInspectionRequest<T> unselectOrderLine(){
       unselectProperty(LineInspection.ORDER_LINE_PROPERTY);
       return this;
    }
    public LineInspectionRequest<T> selectCommercePlatformIdOnly(){
       selectProperty(LineInspection.COMMERCE_PLATFORM_PROPERTY);
       return this;
    }

    public LineInspectionRequest<T> selectCommercePlatform(){
        return selectCommercePlatformWith(Q.commercePlatforms().unlimited().selectSelf());
    }

    public LineInspectionRequest<T> selectCommercePlatformWith(CommercePlatformRequest commercePlatform){
       selectProperty(LineInspection.COMMERCE_PLATFORM_PROPERTY);
       enhanceRelation(LineInspection.COMMERCE_PLATFORM_PROPERTY, commercePlatform,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.RELATION_SELECT, "selectCommercePlatformWith", null, LineInspection.COMMERCE_PLATFORM_PROPERTY));
       return this;
    }

    public LineInspectionRequest<T> unselectCommercePlatform(){
       unselectProperty(LineInspection.COMMERCE_PLATFORM_PROPERTY);
       return this;
    }
    public LineInspectionRequest<T> selectVersion(){
       selectProperty(LineInspection.VERSION_PROPERTY);
       return this;
    }

    /**
     * fill the version with customized rawSqlSegment, TEAQL uses ({rawSqlSegment} AS  version) to fetch version property.
     * @param rawSqlSegment  customized rawSqlSegment
     */




    public LineInspectionRequest<T> unselectVersion(){
       unselectProperty(LineInspection.VERSION_PROPERTY);
       return this;
    }

    public LineInspectionRequest<T> withId(Operator operator, Object... values){
       return appendSearchCriteria(createIdCriteria(operator, values));
    }

    public SearchCriteria createIdCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(LineInspection.ID_PROPERTY, operator, values);
    }

    public LineInspectionRequest<T> withIdIsNot(Long id){
       return withId(Operator.NOT_EQUAL, id);
    }

    public LineInspectionRequest<T> withIdIn(Long... id){
       return withId(Operator.IN, (Object[])id);
    }

    public LineInspectionRequest<T> withIdNotIn(Long... id){
       return withId(Operator.NOT_IN, (Object[])id);
    }
    public LineInspectionRequest<T> withIdIs(Long id){
       return withId(Operator.EQUAL, id);
    }



    public LineInspectionRequest<T> filterByResultCode(String... resultCode){
      if (resultCode == null || resultCode.length == 0) {
        throw new IllegalArgumentException("filterByResultCode parameter resultCode cannot be empty");
      }
      return appendSearchCriteria(createResultCodeCriteria(Operator.EQUAL, (Object[])resultCode));
    }

    public LineInspectionRequest<T> withResultCode(Operator operator, Object... values){
       return appendSearchCriteria(createResultCodeCriteria(operator, values));
    }

    public LineInspectionRequest<T> withResultCodeIsUnknown(){
       return withResultCode(Operator.IS_NULL);
    }

    public LineInspectionRequest<T> withResultCodeIsKnown(){
       return withResultCode(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createResultCodeCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(LineInspection.RESULT_CODE_PROPERTY, operator, values);
    }

    public LineInspectionRequest<T> withResultCodeIsNot(String resultCode){
       return withResultCode(Operator.NOT_EQUAL, resultCode);
    }

    public LineInspectionRequest<T> withResultCodeIn(String... resultCode){
       return withResultCode(Operator.IN, (Object[])resultCode);
    }

    public LineInspectionRequest<T> withResultCodeNotIn(String... resultCode){
       return withResultCode(Operator.NOT_IN, (Object[])resultCode);
    }
    public LineInspectionRequest<T> withResultCodeGreaterThan(String resultCode){
       return withResultCode(Operator.GREATER_THAN, resultCode);
    }

    public LineInspectionRequest<T> withResultCodeGreaterThanOrEqualTo(String resultCode){
       return withResultCode(Operator.GREATER_THAN_OR_EQUAL, resultCode);
    }

    public LineInspectionRequest<T> withResultCodeLessThan(String resultCode){
       return withResultCode(Operator.LESS_THAN, resultCode);
    }

    public LineInspectionRequest<T> withResultCodeLessThanOrEqualTo(String resultCode){
       return withResultCode(Operator.LESS_THAN_OR_EQUAL, resultCode);
    }

    public LineInspectionRequest<T> withResultCodeBetween(String startOfResultCode, String endOfResultCode){
       return withResultCode(Operator.BETWEEN, startOfResultCode, endOfResultCode);
    }
    public LineInspectionRequest<T> withResultCodeStartingWith(String resultCode){
       return withResultCode(Operator.BEGIN_WITH, resultCode);
    }
    public LineInspectionRequest<T> withResultCodeContaining(String resultCode){
       return withResultCode(Operator.CONTAIN, resultCode);
    }

    public LineInspectionRequest<T> withResultCodeNotContaining(String resultCode){
       return withResultCode(Operator.NOT_CONTAIN, resultCode);
    }

    public LineInspectionRequest<T> withResultCodeNotStartingWith(String resultCode){
       return withResultCode(Operator.NOT_BEGIN_WITH, resultCode);
    }

    public LineInspectionRequest<T> withResultCodeEndingWith(String resultCode){
       return withResultCode(Operator.END_WITH, resultCode);
    }

    public LineInspectionRequest<T> withResultCodeNotEndingWith(String resultCode){
       return withResultCode(Operator.NOT_END_WITH, resultCode);
    }

    public LineInspectionRequest<T> withResultCodeIs(String resultCode){
       return withResultCode(Operator.EQUAL, resultCode);
    }

    public LineInspectionRequest<T> withResultCodeSoundingLike(String resultCode){
       return withResultCode(Operator.SOUNDS_LIKE, resultCode);
    }



    public LineInspectionRequest<T> filterByOrderLine(OrderLine... orderLine){
      if (orderLine == null || orderLine.length == 0) {
        throw new IllegalArgumentException("filterByOrderLine parameter orderLine cannot be empty");
      }
      return appendSearchCriteria(createOrderLineCriteria(Operator.EQUAL, (Object[])orderLine));
    }

    public LineInspectionRequest<T> withOrderLine(Operator operator, Object... values){
       return appendSearchCriteria(createOrderLineCriteria(operator, values));
    }

    public LineInspectionRequest<T> withOrderLineIsUnknown(){
       return withOrderLine(Operator.IS_NULL);
    }

    public LineInspectionRequest<T> withOrderLineIsKnown(){
       return withOrderLine(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createOrderLineCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(LineInspection.ORDER_LINE_PROPERTY, operator, values);
    }

    public LineInspectionRequest<T> filterByOrderLine(Long orderLine){
      if(orderLine == null){
         return this;
      }
      return withOrderLine(Operator.EQUAL, orderLine);
    }
    public LineInspectionRequest<T> withOrderLineMatching(OrderLineRequest orderLine){
       return appendSearchCriteria(new SubQuerySearchCriteria(LineInspection.ORDER_LINE_PROPERTY, orderLine, OrderLine.ID_PROPERTY));
    }

    public LineInspectionRequest<T> withoutOrderLineMatching(OrderLineRequest orderLine){
       return appendSearchCriteria(SearchCriteria.not(
           new SubQuerySearchCriteria(LineInspection.ORDER_LINE_PROPERTY, orderLine, OrderLine.ID_PROPERTY)));
    }

    public LineInspectionRequest<T> filterByCommercePlatform(CommercePlatform... commercePlatform){
      if (commercePlatform == null || commercePlatform.length == 0) {
        throw new IllegalArgumentException("filterByCommercePlatform parameter commercePlatform cannot be empty");
      }
      return appendSearchCriteria(createCommercePlatformCriteria(Operator.EQUAL, (Object[])commercePlatform));
    }

    public LineInspectionRequest<T> withCommercePlatform(Operator operator, Object... values){
       return appendSearchCriteria(createCommercePlatformCriteria(operator, values));
    }

    public LineInspectionRequest<T> withCommercePlatformIsUnknown(){
       return withCommercePlatform(Operator.IS_NULL);
    }

    public LineInspectionRequest<T> withCommercePlatformIsKnown(){
       return withCommercePlatform(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createCommercePlatformCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(LineInspection.COMMERCE_PLATFORM_PROPERTY, operator, values);
    }

    public LineInspectionRequest<T> filterByCommercePlatform(Long commercePlatform){
      if(commercePlatform == null){
         return this;
      }
      return withCommercePlatform(Operator.EQUAL, commercePlatform);
    }
    public LineInspectionRequest<T> withCommercePlatformMatching(CommercePlatformRequest commercePlatform){
       return appendSearchCriteria(new SubQuerySearchCriteria(LineInspection.COMMERCE_PLATFORM_PROPERTY, commercePlatform, CommercePlatform.ID_PROPERTY));
    }

    public LineInspectionRequest<T> withoutCommercePlatformMatching(CommercePlatformRequest commercePlatform){
       return appendSearchCriteria(SearchCriteria.not(
           new SubQuerySearchCriteria(LineInspection.COMMERCE_PLATFORM_PROPERTY, commercePlatform, CommercePlatform.ID_PROPERTY)));
    }

    public LineInspectionRequest<T> filterByVersion(Long... version){
      if (version == null || version.length == 0) {
        throw new IllegalArgumentException("filterByVersion parameter version cannot be empty");
      }
      return appendSearchCriteria(createVersionCriteria(Operator.EQUAL, (Object[])version));
    }

    public LineInspectionRequest<T> withVersion(Operator operator, Object... values){
       return appendSearchCriteria(createVersionCriteria(operator, values));
    }

    public LineInspectionRequest<T> withVersionIsUnknown(){
       return withVersion(Operator.IS_NULL);
    }

    public LineInspectionRequest<T> withVersionIsKnown(){
       return withVersion(Operator.IS_NOT_NULL);
    }

    public SearchCriteria createVersionCriteria(Operator operator, Object... values) {
        return createBasicSearchCriteria(LineInspection.VERSION_PROPERTY, operator, values);
    }

    public LineInspectionRequest<T> withVersionIs(Long version){
       return withVersion(Operator.EQUAL, version);
    }

    public LineInspectionRequest<T> withVersionIsNot(Long version){
       return withVersion(Operator.NOT_EQUAL, version);
    }

    public LineInspectionRequest<T> withVersionIn(Long... version){
       return withVersion(Operator.IN, (Object[])version);
    }

    public LineInspectionRequest<T> withVersionNotIn(Long... version){
       return withVersion(Operator.NOT_IN, (Object[])version);
    }
    public LineInspectionRequest<T> withVersionGreaterThan(Long version){
       return withVersion(Operator.GREATER_THAN, version);
    }

    public LineInspectionRequest<T> withVersionGreaterThanOrEqualTo(Long version){
       return withVersion(Operator.GREATER_THAN_OR_EQUAL, version);
    }

    public LineInspectionRequest<T> withVersionLessThan(Long version){
       return withVersion(Operator.LESS_THAN, version);
    }

    public LineInspectionRequest<T> withVersionLessThanOrEqualTo(Long version){
       return withVersion(Operator.LESS_THAN_OR_EQUAL, version);
    }

    public LineInspectionRequest<T> withVersionBetween(Long startOfVersion, Long endOfVersion){
       return withVersion(Operator.BETWEEN, startOfVersion, endOfVersion);
    }



    public LineInspectionRequest<T> count(){
        super.count();
        setPageCountOperation(io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.NAMED_COUNT, "count", null, null));
        return this;
    }
    public LineInspectionRequest<T> countAs(String retName){
        super.count(retName);
        setPageCountOperation(io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.NAMED_COUNT, "countAs", retName, null));
        return this;
    }
    public LineInspectionRequest<T> groupByOrderLineWithDetails(){
       return groupByOrderLineWithDetails(Q.orderLines().unlimited());
    }

    public LineInspectionRequest<T> groupByOrderLineWithDetails(OrderLineRequest subRequest){
       aggregate(LineInspection.ORDER_LINE_PROPERTY, subRequest);
       return this;
    }

    public LineInspectionRequest<T> groupByCommercePlatformWithDetails(){
       return groupByCommercePlatformWithDetails(Q.commercePlatforms().unlimited());
    }

    public LineInspectionRequest<T> groupByCommercePlatformWithDetails(CommercePlatformRequest subRequest){
       aggregate(LineInspection.COMMERCE_PLATFORM_PROPERTY, subRequest);
       return this;
    }


    public LineInspectionRequest<T> countDistinctId(){
        return countDistinctIdAs("id_distinct_count");
    }

    public LineInspectionRequest<T> countDistinctIdAs(String alias){
        super.countDistinctProperty(alias, LineInspection.ID_PROPERTY);
        return this;
    }
    public LineInspectionRequest<T> countDistinctResultCode(){
        return countDistinctResultCodeAs("result_code_distinct_count");
    }

    public LineInspectionRequest<T> countDistinctResultCodeAs(String alias){
        super.countDistinctProperty(alias, LineInspection.RESULT_CODE_PROPERTY);
        return this;
    }
    public LineInspectionRequest<T> countDistinctOrderLine(){
        return countDistinctOrderLineAs("order_line_distinct_count");
    }

    public LineInspectionRequest<T> countDistinctOrderLineAs(String alias){
        super.countDistinctProperty(alias, LineInspection.ORDER_LINE_PROPERTY);
        return this;
    }
    public LineInspectionRequest<T> countDistinctCommercePlatform(){
        return countDistinctCommercePlatformAs("commerce_platform_distinct_count");
    }

    public LineInspectionRequest<T> countDistinctCommercePlatformAs(String alias){
        super.countDistinctProperty(alias, LineInspection.COMMERCE_PLATFORM_PROPERTY);
        return this;
    }
    public LineInspectionRequest<T> countDistinctVersion(){
        return countDistinctVersionAs("version_distinct_count");
    }

    public LineInspectionRequest<T> countDistinctVersionAs(String alias){
        super.countDistinctProperty(alias, LineInspection.VERSION_PROPERTY);
        return this;
    }

    public LineInspectionRequest<T> groupById(){
       groupBy(LineInspection.ID_PROPERTY);
       return this;
    }

    public LineInspectionRequest<T> groupByIdAs(String retName){
       groupBy(retName, LineInspection.ID_PROPERTY);
       return this;
    }

    public LineInspectionRequest<T> groupByIdWithFunction(String retName, AggrFunction function){
       groupBy(retName, LineInspection.ID_PROPERTY, function);
       return this;
    }

    public LineInspectionRequest<T> groupByResultCode(){
       groupBy(LineInspection.RESULT_CODE_PROPERTY);
       return this;
    }

    public LineInspectionRequest<T> groupByResultCodeAs(String retName){
       groupBy(retName, LineInspection.RESULT_CODE_PROPERTY);
       return this;
    }

    public LineInspectionRequest<T> groupByResultCodeWithFunction(String retName, AggrFunction function){
       groupBy(retName, LineInspection.RESULT_CODE_PROPERTY, function);
       return this;
    }
    public LineInspectionRequest<T> groupByOrderLineWith(OrderLineRequest subRequest){
       groupBy(LineInspection.ORDER_LINE_PROPERTY, subRequest,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "groupByOrderLineWith", null, "order_line"));
       return this;
    }
    public LineInspectionRequest<T> groupByOrderLine(){
       groupBy(LineInspection.ORDER_LINE_PROPERTY);
       return this;
    }

    public LineInspectionRequest<T> groupByOrderLineAs(String retName){
       groupBy(retName, LineInspection.ORDER_LINE_PROPERTY);
       return this;
    }

    public LineInspectionRequest<T> groupByOrderLineWithFunction(String retName, AggrFunction function){
       groupBy(retName, LineInspection.ORDER_LINE_PROPERTY, function);
       return this;
    }
    public LineInspectionRequest<T> groupByCommercePlatformWith(CommercePlatformRequest subRequest){
       groupBy(LineInspection.COMMERCE_PLATFORM_PROPERTY, subRequest,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "groupByCommercePlatformWith", null, "commerce_platform"));
       return this;
    }
    public LineInspectionRequest<T> groupByCommercePlatform(){
       groupBy(LineInspection.COMMERCE_PLATFORM_PROPERTY);
       return this;
    }

    public LineInspectionRequest<T> groupByCommercePlatformAs(String retName){
       groupBy(retName, LineInspection.COMMERCE_PLATFORM_PROPERTY);
       return this;
    }

    public LineInspectionRequest<T> groupByCommercePlatformWithFunction(String retName, AggrFunction function){
       groupBy(retName, LineInspection.COMMERCE_PLATFORM_PROPERTY, function);
       return this;
    }

    public LineInspectionRequest<T> groupByVersion(){
       groupBy(LineInspection.VERSION_PROPERTY);
       return this;
    }

    public LineInspectionRequest<T> groupByVersionAs(String retName){
       groupBy(retName, LineInspection.VERSION_PROPERTY);
       return this;
    }

    public LineInspectionRequest<T> groupByVersionWithFunction(String retName, AggrFunction function){
       groupBy(retName, LineInspection.VERSION_PROPERTY, function);
       return this;
    }



    public LineInspectionRequest<T> orderByIdAscending(){
       addOrderByAscending(LineInspection.ID_PROPERTY);
       return this;
    }

    public LineInspectionRequest<T> orderByIdDescending(){
       addOrderByDescending(LineInspection.ID_PROPERTY);
       return this;
    }

    public LineInspectionRequest<T> orderByResultCodeAscending(){
       addOrderByAscending(LineInspection.RESULT_CODE_PROPERTY);
       return this;
    }

    public LineInspectionRequest<T> orderByResultCodeDescending(){
       addOrderByDescending(LineInspection.RESULT_CODE_PROPERTY);
       return this;
    }
    public LineInspectionRequest<T> orderByResultCodeAscendingUsingGBK(){
       addOrderByAscendingUsingGBK(LineInspection.RESULT_CODE_PROPERTY);
       return this;
    }

    public LineInspectionRequest<T> orderByResultCodeDescendingUsingGBK(){
       addOrderByDescendingUsingGBK(LineInspection.RESULT_CODE_PROPERTY);
       return this;
    }
    public LineInspectionRequest<T> orderByOrderLineAscending(){
       addOrderByAscending(LineInspection.ORDER_LINE_PROPERTY);
       return this;
    }

    public LineInspectionRequest<T> orderByOrderLineDescending(){
       addOrderByDescending(LineInspection.ORDER_LINE_PROPERTY);
       return this;
    }

    public LineInspectionRequest<T> orderByCommercePlatformAscending(){
       addOrderByAscending(LineInspection.COMMERCE_PLATFORM_PROPERTY);
       return this;
    }

    public LineInspectionRequest<T> orderByCommercePlatformDescending(){
       addOrderByDescending(LineInspection.COMMERCE_PLATFORM_PROPERTY);
       return this;
    }

    public LineInspectionRequest<T> orderByVersionAscending(){
       addOrderByAscending(LineInspection.VERSION_PROPERTY);
       return this;
    }

    public LineInspectionRequest<T> orderByVersionDescending(){
       addOrderByDescending(LineInspection.VERSION_PROPERTY);
       return this;
    }


    public OrderLineRequest rollUpToOrderLine(){
       OrderLineRequest orderLine = Q.orderLines().unlimited();
       this.internalRollUpTo("order_line", orderLine,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "rollUpToOrderLine", null, "order_line"));
       return orderLine;
    }

    public CommercePlatformRequest rollUpToCommercePlatform(){
       CommercePlatformRequest commercePlatform = Q.commercePlatforms().unlimited();
       this.internalRollUpTo("commerce_platform", commercePlatform,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.AGGREGATE, "rollUpToCommercePlatform", null, "commerce_platform"));
       return commercePlatform;
    }



   public LineInspectionRequest<T> facetByOrderLineAs(String facetName, OrderLineRequest orderLine){
       return facetByOrderLineAs(facetName, orderLine, true);
   }

   public LineInspectionRequest<T> facetByOrderLineAs(String facetName, OrderLineRequest orderLine, boolean includeAllFacets){
       addFacet(facetName, LineInspection.ORDER_LINE_PROPERTY, orderLine, includeAllFacets,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.FACET, "facetByOrderLineAs", facetName, LineInspection.ORDER_LINE_PROPERTY));
       return this;
   }
   public LineInspectionRequest<T> facetByCommercePlatformAs(String facetName, CommercePlatformRequest commercePlatform){
       return facetByCommercePlatformAs(facetName, commercePlatform, true);
   }

   public LineInspectionRequest<T> facetByCommercePlatformAs(String facetName, CommercePlatformRequest commercePlatform, boolean includeAllFacets){
       addFacet(facetName, LineInspection.COMMERCE_PLATFORM_PROPERTY, commercePlatform, includeAllFacets,
           io.teaql.core.QueryOperation.nativeMethod(io.teaql.core.QueryOperation.Kind.FACET, "facetByCommercePlatformAs", facetName, LineInspection.COMMERCE_PLATFORM_PROPERTY));
       return this;
   }


    /**
     * get topN records
     * @param topN  records number
     */
    public LineInspectionRequest<T> top(int topN) {
        super.top(topN);
        return this;
    }

    /** Cross-runtime bounded-query alias. */
    public LineInspectionRequest<T> limit(int limit) {
        return top(limit);
    }

    /**
     * get records from offset(inclusive) to offset+size(exclusive)
     * @param offset record offset
     * @param size records number
     */
    public LineInspectionRequest<T> offset(int offset, int size) {
        super.offset(offset, size);
        return this;
    }

    /**
     * retrieve all records
     */
    public LineInspectionRequest<T> unlimited() {
        super.unlimited();
        return this;
    }

    /**
     * get records of one page
     * @param pageNumber page number(1-based)
     * @param pageSize page size
     */
    public LineInspectionRequest<T> page(int pageNumber, int pageSize) {
        int offset = (pageNumber - 1) * pageSize;
        return offset(offset, pageSize);
   }

    /**
     * get records of one page, default page size is 10
     * @param pageNumber page number(1-based)
     */
    public LineInspectionRequest<T> page(int pageNumber) {
        return page(pageNumber, 10);
   }
}