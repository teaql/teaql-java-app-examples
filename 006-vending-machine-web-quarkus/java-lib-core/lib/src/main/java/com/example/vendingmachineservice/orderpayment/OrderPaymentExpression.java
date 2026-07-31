package com.example.vendingmachineservice.orderpayment;

import com.example.vendingmachineservice.paymentmethod.PaymentMethod;
import com.example.vendingmachineservice.paymentmethod.PaymentMethodExpression;
import com.example.vendingmachineservice.paymentstatus.PaymentStatus;
import com.example.vendingmachineservice.paymentstatus.PaymentStatusExpression;
import com.example.vendingmachineservice.vendingorder.VendingOrder;
import com.example.vendingmachineservice.vendingorder.VendingOrderExpression;
import io.teaql.core.UserContext;
import io.teaql.core.value.BaseEntityExpression;
import io.teaql.core.value.Expression;
import io.teaql.core.value.ExpressionAdaptor;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.function.Function;

public class OrderPaymentExpression<T, E, U extends OrderPayment> extends ExpressionAdaptor<T, E, U> implements BaseEntityExpression<T, U> {
    public OrderPaymentExpression(Expression<T, U> expression){
        super(expression);
    }

    public OrderPaymentExpression(Expression<T, E> expression, Function<E, U> function){
        super(expression, function);
    }

     public OrderPaymentExpression<T, U, U> updateId(Long id){
        return new OrderPaymentExpression(this, $it -> {((OrderPayment)$it).__internalSet("id", id); return this;});
     }

     public OrderPaymentExpression<T, U, U> save(UserContext userContext){
        return new OrderPaymentExpression(this, $it -> ((OrderPayment)$it).auditAs("Saved by Expression").save(userContext));
     }

     public OrderPaymentExpression<T, U, U> save(String intent, UserContext userContext){
        return new OrderPaymentExpression(this, $it -> ((OrderPayment)$it).auditAs(intent).save(userContext));
     }

     public boolean isNull() {
        return resolve() == null;
     }


    public VendingOrderExpression<T, U, VendingOrder> getVendingOrder(){
       return new VendingOrderExpression(this, $it ->  ((OrderPayment)$it).getVendingOrder());
    }

    public OrderPaymentExpression<T, U, U> updateVendingOrder(VendingOrder vendingOrder){
       return new OrderPaymentExpression(this, $it ->  ((OrderPayment)$it).updateVendingOrder(vendingOrder));
    }

    public PaymentMethodExpression<T, U, PaymentMethod> getPaymentMethod(){
       return new PaymentMethodExpression(this, $it ->  ((OrderPayment)$it).getPaymentMethod());
    }

    public OrderPaymentExpression<T, U, U> updatePaymentMethodToCash(){
       return new OrderPaymentExpression(this, $it ->  ((OrderPayment)$it).updatePaymentMethodToCash());
    }
    public OrderPaymentExpression<T, U, U> updatePaymentMethodToWechatPay(){
       return new OrderPaymentExpression(this, $it ->  ((OrderPayment)$it).updatePaymentMethodToWechatPay());
    }
    public OrderPaymentExpression<T, U, U> updatePaymentMethodToAlipay(){
       return new OrderPaymentExpression(this, $it ->  ((OrderPayment)$it).updatePaymentMethodToAlipay());
    }

    public PaymentStatusExpression<T, U, PaymentStatus> getStatus(){
       return new PaymentStatusExpression(this, $it ->  ((OrderPayment)$it).getStatus());
    }

    public OrderPaymentExpression<T, U, U> updateStatusToUnpaid(){
       return new OrderPaymentExpression(this, $it ->  ((OrderPayment)$it).updateStatusToUnpaid());
    }
    public OrderPaymentExpression<T, U, U> updateStatusToPaid(){
       return new OrderPaymentExpression(this, $it ->  ((OrderPayment)$it).updateStatusToPaid());
    }
    public OrderPaymentExpression<T, U, U> updateStatusToRefunded(){
       return new OrderPaymentExpression(this, $it ->  ((OrderPayment)$it).updateStatusToRefunded());
    }

    public Expression<T, BigDecimal> getAmount(){
       return apply(OrderPayment::getAmount);
    }
    public OrderPaymentExpression<T, U, U> updateAmount(BigDecimal amount){
       return new OrderPaymentExpression(this, $it ->  ((OrderPayment)$it).updateAmount(amount));
    }

    public Expression<T, LocalDateTime> getPayTime(){
       return apply(OrderPayment::getPayTime);
    }
    public OrderPaymentExpression<T, U, U> updatePayTime(LocalDateTime payTime){
       return new OrderPaymentExpression(this, $it ->  ((OrderPayment)$it).updatePayTime(payTime));
    }

}