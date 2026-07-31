package com.example.vendingmachineservice.vendingorder;

import com.example.vendingmachineservice.orderpayment.OrderPayment;
import com.example.vendingmachineservice.orderpayment.OrderPaymentListExpression;
import com.example.vendingmachineservice.orderstatus.OrderStatus;
import com.example.vendingmachineservice.orderstatus.OrderStatusExpression;
import com.example.vendingmachineservice.vendingmachine.VendingMachine;
import com.example.vendingmachineservice.vendingmachine.VendingMachineExpression;
import com.example.vendingmachineservice.vendingorderitem.VendingOrderItem;
import com.example.vendingmachineservice.vendingorderitem.VendingOrderItemListExpression;
import io.teaql.core.UserContext;
import io.teaql.core.value.BaseEntityExpression;
import io.teaql.core.value.Expression;
import io.teaql.core.value.ExpressionAdaptor;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.function.Function;

public class VendingOrderExpression<T, E, U extends VendingOrder> extends ExpressionAdaptor<T, E, U> implements BaseEntityExpression<T, U> {
    public VendingOrderExpression(Expression<T, U> expression){
        super(expression);
    }

    public VendingOrderExpression(Expression<T, E> expression, Function<E, U> function){
        super(expression, function);
    }

     public VendingOrderExpression<T, U, U> updateId(Long id){
        return new VendingOrderExpression(this, $it -> {((VendingOrder)$it).__internalSet("id", id); return this;});
     }

     public VendingOrderExpression<T, U, U> save(UserContext userContext){
        return new VendingOrderExpression(this, $it -> ((VendingOrder)$it).auditAs("Saved by Expression").save(userContext));
     }

     public VendingOrderExpression<T, U, U> save(String intent, UserContext userContext){
        return new VendingOrderExpression(this, $it -> ((VendingOrder)$it).auditAs(intent).save(userContext));
     }

     public boolean isNull() {
        return resolve() == null;
     }


    public VendingMachineExpression<T, U, VendingMachine> getVendingMachine(){
       return new VendingMachineExpression(this, $it ->  ((VendingOrder)$it).getVendingMachine());
    }

    public VendingOrderExpression<T, U, U> updateVendingMachine(VendingMachine vendingMachine){
       return new VendingOrderExpression(this, $it ->  ((VendingOrder)$it).updateVendingMachine(vendingMachine));
    }

    public OrderStatusExpression<T, U, OrderStatus> getStatus(){
       return new OrderStatusExpression(this, $it ->  ((VendingOrder)$it).getStatus());
    }

    public VendingOrderExpression<T, U, U> updateStatusToPending(){
       return new VendingOrderExpression(this, $it ->  ((VendingOrder)$it).updateStatusToPending());
    }
    public VendingOrderExpression<T, U, U> updateStatusToPaid(){
       return new VendingOrderExpression(this, $it ->  ((VendingOrder)$it).updateStatusToPaid());
    }
    public VendingOrderExpression<T, U, U> updateStatusToCompleted(){
       return new VendingOrderExpression(this, $it ->  ((VendingOrder)$it).updateStatusToCompleted());
    }
    public VendingOrderExpression<T, U, U> updateStatusToCancelled(){
       return new VendingOrderExpression(this, $it ->  ((VendingOrder)$it).updateStatusToCancelled());
    }

    public Expression<T, BigDecimal> getTotalAmount(){
       return apply(VendingOrder::getTotalAmount);
    }
    public VendingOrderExpression<T, U, U> updateTotalAmount(BigDecimal totalAmount){
       return new VendingOrderExpression(this, $it ->  ((VendingOrder)$it).updateTotalAmount(totalAmount));
    }

    public Expression<T, LocalDateTime> getCreateTime(){
       return apply(VendingOrder::getCreateTime);
    }
    public VendingOrderExpression<T, U, U> updateCreateTime(LocalDateTime createTime){
       return new VendingOrderExpression(this, $it ->  ((VendingOrder)$it).updateCreateTime(createTime));
    }

    public Expression<T, LocalDateTime> getUpdateTime(){
       return apply(VendingOrder::getUpdateTime);
    }
    public VendingOrderExpression<T, U, U> updateUpdateTime(LocalDateTime updateTime){
       return new VendingOrderExpression(this, $it ->  ((VendingOrder)$it).updateUpdateTime(updateTime));
    }

    public OrderPaymentListExpression<T, U, OrderPayment> getOrderPaymentList(){
        return new OrderPaymentListExpression(this, $it ->  ((VendingOrder)$it).getOrderPaymentList());
    }
    public VendingOrderItemListExpression<T, U, VendingOrderItem> getVendingOrderItemList(){
        return new VendingOrderItemListExpression(this, $it ->  ((VendingOrder)$it).getVendingOrderItemList());
    }
    public VendingOrderExpression<T, U, U> addOrderPayment(OrderPayment orderPayment){
       return new VendingOrderExpression(this, $it ->  ((VendingOrder)$it).addOrderPayment(orderPayment));
    }
    public VendingOrderExpression<T, U, U> addVendingOrderItem(VendingOrderItem vendingOrderItem){
       return new VendingOrderExpression(this, $it ->  ((VendingOrder)$it).addVendingOrderItem(vendingOrderItem));
    }
}