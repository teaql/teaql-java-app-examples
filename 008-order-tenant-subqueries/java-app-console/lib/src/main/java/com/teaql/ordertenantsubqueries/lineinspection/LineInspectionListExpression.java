
package com.teaql.ordertenantsubqueries.lineinspection;

import io.teaql.core.SmartList;
import io.teaql.core.value.Expression;
import io.teaql.core.value.SmartListExpression;
import java.util.function.Function;

public class LineInspectionListExpression<T, E, U extends LineInspection> extends SmartListExpression<T, E, U> {
    public LineInspectionListExpression(Expression<T, SmartList<U>> expression){
        super(expression);
    }

    public LineInspectionListExpression(Expression<T, E> expression, Function<E, SmartList<U>> function){
        super(expression, function);
    }

    public LineInspectionExpression<T, U, U> first() {
       return new LineInspectionExpression(super.first());
    }

    public LineInspectionExpression<T, U, U> get(int index) {
      return new LineInspectionExpression(super.get(index));
    }
}