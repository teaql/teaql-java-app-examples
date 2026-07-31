package com.example.vendingmachineservice.orderpayment;

import com.example.vendingmachineservice.Constants;
import com.example.vendingmachineservice.paymentmethod.PaymentMethod;
import com.example.vendingmachineservice.paymentstatus.PaymentStatus;
import com.example.vendingmachineservice.vendingorder.VendingOrder;
import io.teaql.core.Audited;
import io.teaql.core.BaseEntity;
import io.teaql.core.EntityStatus;
import io.teaql.core.FrameworkInternal;
import io.teaql.core.RemoteInput;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * [TEAQL AI WARNING]
 * TeaQL was explicitly designed to PREVENT AI hallucinations and random guessing.
 * DO NOT GUESS METHOD NAMES!
 * The methods listed below are the ONLY valid ways to interact with this entity.
 * If you encounter compilation errors (e.g., method not found), DO NOT guess another method name.
 * Read the method signatures in this file before proceeding.
 */
public class OrderPayment extends BaseEntity implements RemoteInput {
    public static String INTERNAL_TYPE = "OrderPayment";

    public static final String VENDING_ORDER_PROPERTY = "vendingOrder";
    public static final String PAYMENT_METHOD_PROPERTY = "paymentMethod";
    public static final String STATUS_PROPERTY = "status";
    public static final String AMOUNT_PROPERTY = "amount";
    public static final String PAY_TIME_PROPERTY = "payTime";
    private VendingOrder vendingOrder;
    private PaymentMethod paymentMethod;
    private PaymentStatus status;
    private BigDecimal amount;
    private LocalDateTime payTime;

    public VendingOrder getVendingOrder(){
        return this.vendingOrder;
    }
    public PaymentMethod getPaymentMethod(){
        return this.paymentMethod;
    }
    public PaymentStatus getStatus(){
        return this.status;
    }
    public BigDecimal getAmount(){
        return this.amount;
    }
    public LocalDateTime getPayTime(){
        return this.payTime;
    }
    public OrderPayment updateVendingOrder(VendingOrder vendingOrder){
        if(Objects.equals(this.vendingOrder, vendingOrder)){
            return this;
        }
        handleUpdate(VENDING_ORDER_PROPERTY, getVendingOrder(), vendingOrder);
        this.vendingOrder = vendingOrder;
        return this;
    }
    protected OrderPayment updatePaymentMethod(PaymentMethod paymentMethod){
        if(Objects.equals(this.paymentMethod, paymentMethod)){
            return this;
        }
        handleUpdate(PAYMENT_METHOD_PROPERTY, getPaymentMethod(), paymentMethod);
        this.paymentMethod = paymentMethod;
        return this;
    }
    protected OrderPayment updateStatus(PaymentStatus status){
        if(Objects.equals(this.status, status)){
            return this;
        }
        handleUpdate(STATUS_PROPERTY, getStatus(), status);
        this.status = status;
        return this;
    }
    public OrderPayment updateAmount(BigDecimal amount){
        if(Objects.equals(this.amount, amount)){
            return this;
        }
        handleUpdate(AMOUNT_PROPERTY, getAmount(), amount);
        this.amount = amount;
        return this;
    }
    public OrderPayment updatePayTime(LocalDateTime payTime){
        if(Objects.equals(this.payTime, payTime)){
            return this;
        }
        handleUpdate(PAY_TIME_PROPERTY, getPayTime(), payTime);
        this.payTime = payTime;
        return this;
    }
    public boolean isPaymentMethodCash(){
        return Objects.equals(getPaymentMethod(), Constants.PAYMENT_METHOD_CASH);
    }

    public OrderPayment updatePaymentMethodToCash(){
        return updatePaymentMethod(Constants.PAYMENT_METHOD_CASH);
    }
    public boolean isPaymentMethodWechatPay(){
        return Objects.equals(getPaymentMethod(), Constants.PAYMENT_METHOD_WECHAT_PAY);
    }

    public OrderPayment updatePaymentMethodToWechatPay(){
        return updatePaymentMethod(Constants.PAYMENT_METHOD_WECHAT_PAY);
    }
    public boolean isPaymentMethodAlipay(){
        return Objects.equals(getPaymentMethod(), Constants.PAYMENT_METHOD_ALIPAY);
    }

    public OrderPayment updatePaymentMethodToAlipay(){
        return updatePaymentMethod(Constants.PAYMENT_METHOD_ALIPAY);
    }
    public boolean isStatusUnpaid(){
        return Objects.equals(getStatus(), Constants.PAYMENT_STATUS_UNPAID);
    }

    public OrderPayment updateStatusToUnpaid(){
        return updateStatus(Constants.PAYMENT_STATUS_UNPAID);
    }
    public boolean isStatusPaid(){
        return Objects.equals(getStatus(), Constants.PAYMENT_STATUS_PAID);
    }

    public OrderPayment updateStatusToPaid(){
        return updateStatus(Constants.PAYMENT_STATUS_PAID);
    }
    public boolean isStatusRefunded(){
        return Objects.equals(getStatus(), Constants.PAYMENT_STATUS_REFUNDED);
    }

    public OrderPayment updateStatusToRefunded(){
        return updateStatus(Constants.PAYMENT_STATUS_REFUNDED);
    }

    public static OrderPayment refer(Long id){
        OrderPayment refer = new OrderPayment();
        refer.__internalSet("id", id);
        refer.set$status(EntityStatus.REFER);
        return refer;
    }
    @Override
    public String typeName(){
        return INTERNAL_TYPE;
    }

    public OrderPayment comment(String comment){
        this.setComment(comment);
        return this;
    }

    @Override
    @SuppressWarnings("unchecked")
    public Audited<OrderPayment> auditAs(String action) {
        return super.auditAs(action);
    }

    // ===== Framework Internal: generated switch dispatch =====
    @Override
    @FrameworkInternal
    public void __internalSet(String property, Object value) {
        switch (property) {
            case "vendingOrder": this.vendingOrder = (VendingOrder) value; break;

            case "paymentMethod": this.paymentMethod = (PaymentMethod) value; break;

            case "status": this.status = (PaymentStatus) value; break;

            case "amount": this.amount = (BigDecimal) value; break;

            case "payTime": this.payTime = (LocalDateTime) value; break;

            default: super.__internalSet(property, value);
        }
    }

    @Override
    @FrameworkInternal
    public Object __internalGet(String property) {
        switch (property) {
            case "vendingOrder": return this.vendingOrder;
            case "paymentMethod": return this.paymentMethod;
            case "status": return this.status;
            case "amount": return this.amount;
            case "payTime": return this.payTime;
            default: return super.__internalGet(property);
        }
    }

}