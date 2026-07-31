package com.example.vendingmachineservice.orderpayment;

import com.example.vendingmachineservice.paymentmethod.PaymentMethod;
import com.example.vendingmachineservice.paymentmethod.PaymentMethodChecker;
import com.example.vendingmachineservice.paymentstatus.PaymentStatus;
import com.example.vendingmachineservice.paymentstatus.PaymentStatusChecker;
import com.example.vendingmachineservice.vendingorder.VendingOrder;
import com.example.vendingmachineservice.vendingorder.VendingOrderChecker;
import io.teaql.core.UserContext;
import io.teaql.core.checker.Checker;
import io.teaql.core.checker.ObjectLocation;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class OrderPaymentChecker implements Checker<OrderPayment>{

    public String type(){
        return OrderPayment.INTERNAL_TYPE;
    }

    public void checkAndFix(UserContext _ctx, OrderPayment orderPayment, ObjectLocation _parentLocation){
        if(needCheck(_ctx, orderPayment)){
            markAsChecked(_ctx, orderPayment);
            doCheck(_ctx, orderPayment, _parentLocation);
        }
    }

    public void doCheck(UserContext _ctx, OrderPayment orderPayment, ObjectLocation _parentLocation){
      if((orderPayment == null)){
         return;
      }
      if(orderPayment.newItem()){
        if(orderPayment.getPayTime() == null){
           orderPayment.updatePayTime(java.time.LocalDateTime.now());
        }
      }else if(orderPayment.updateItem()){
      }
      checkVendingOrder(_ctx, orderPayment.getProperty(OrderPayment.VENDING_ORDER_PROPERTY), newLocation(_parentLocation, OrderPayment.VENDING_ORDER_PROPERTY));
      checkPaymentMethod(_ctx, orderPayment.getProperty(OrderPayment.PAYMENT_METHOD_PROPERTY), newLocation(_parentLocation, OrderPayment.PAYMENT_METHOD_PROPERTY));
      checkStatus(_ctx, orderPayment.getProperty(OrderPayment.STATUS_PROPERTY), newLocation(_parentLocation, OrderPayment.STATUS_PROPERTY));
      checkAmount(_ctx, orderPayment.getProperty(OrderPayment.AMOUNT_PROPERTY), newLocation(_parentLocation, OrderPayment.AMOUNT_PROPERTY));
      checkPayTime(_ctx, orderPayment.getProperty(OrderPayment.PAY_TIME_PROPERTY), newLocation(_parentLocation, OrderPayment.PAY_TIME_PROPERTY));
    }

    public void checkVendingOrder(UserContext _ctx, VendingOrder vendingOrder, ObjectLocation _parentLocation){
    requiredCheck(_ctx, _parentLocation, vendingOrder);
    if((vendingOrder == null)){
        return;
    }
    new VendingOrderChecker().checkAndFix(_ctx, vendingOrder, _parentLocation);
    }
    public void checkPaymentMethod(UserContext _ctx, PaymentMethod paymentMethod, ObjectLocation _parentLocation){
    requiredCheck(_ctx, _parentLocation, paymentMethod);
    if((paymentMethod == null)){
        return;
    }
    new PaymentMethodChecker().checkAndFix(_ctx, paymentMethod, _parentLocation);
    }
    public void checkStatus(UserContext _ctx, PaymentStatus status, ObjectLocation _parentLocation){
    requiredCheck(_ctx, _parentLocation, status);
    if((status == null)){
        return;
    }
    new PaymentStatusChecker().checkAndFix(_ctx, status, _parentLocation);
    }
    public void checkAmount(UserContext _ctx, BigDecimal amount, ObjectLocation _parentLocation){
    requiredCheck(_ctx, _parentLocation, amount);
    if((amount == null)){
        return;
    }
    }
    public void checkPayTime(UserContext _ctx, LocalDateTime payTime, ObjectLocation _parentLocation){
    requiredCheck(_ctx, _parentLocation, payTime);
    if((payTime == null)){
        return;
    }
    }
}