package com.example.vendingmachineservice;

import com.example.vendingmachineservice.orderstatus.OrderStatus;
import com.example.vendingmachineservice.paymentmethod.PaymentMethod;
import com.example.vendingmachineservice.paymentstatus.PaymentStatus;
import com.example.vendingmachineservice.vendingmachine.VendingMachine;

public interface Constants  {
  public static final long VENDING_MACHINE_ID = 1l;
  public static final VendingMachine VENDING_MACHINE = VendingMachine.refer(VENDING_MACHINE_ID);
  public static final long ORDER_STATUS_PENDING_ID = 1001l ;
  public static final OrderStatus ORDER_STATUS_PENDING = OrderStatus.refer(ORDER_STATUS_PENDING_ID);public static final long ORDER_STATUS_PAID_ID = 1002l ;
  public static final OrderStatus ORDER_STATUS_PAID = OrderStatus.refer(ORDER_STATUS_PAID_ID);public static final long ORDER_STATUS_COMPLETED_ID = 1003l ;
  public static final OrderStatus ORDER_STATUS_COMPLETED = OrderStatus.refer(ORDER_STATUS_COMPLETED_ID);public static final long ORDER_STATUS_CANCELLED_ID = 1004l ;
  public static final OrderStatus ORDER_STATUS_CANCELLED = OrderStatus.refer(ORDER_STATUS_CANCELLED_ID);
  public static final long PAYMENT_METHOD_CASH_ID = 1001l ;
  public static final PaymentMethod PAYMENT_METHOD_CASH = PaymentMethod.refer(PAYMENT_METHOD_CASH_ID);public static final long PAYMENT_METHOD_WECHAT_PAY_ID = 1002l ;
  public static final PaymentMethod PAYMENT_METHOD_WECHAT_PAY = PaymentMethod.refer(PAYMENT_METHOD_WECHAT_PAY_ID);public static final long PAYMENT_METHOD_ALIPAY_ID = 1003l ;
  public static final PaymentMethod PAYMENT_METHOD_ALIPAY = PaymentMethod.refer(PAYMENT_METHOD_ALIPAY_ID);
  public static final long PAYMENT_STATUS_UNPAID_ID = 1001l ;
  public static final PaymentStatus PAYMENT_STATUS_UNPAID = PaymentStatus.refer(PAYMENT_STATUS_UNPAID_ID);public static final long PAYMENT_STATUS_PAID_ID = 1002l ;
  public static final PaymentStatus PAYMENT_STATUS_PAID = PaymentStatus.refer(PAYMENT_STATUS_PAID_ID);public static final long PAYMENT_STATUS_REFUNDED_ID = 1003l ;
  public static final PaymentStatus PAYMENT_STATUS_REFUNDED = PaymentStatus.refer(PAYMENT_STATUS_REFUNDED_ID);
}