package com.example.vendingmachineservice.vendingorder;

import com.example.vendingmachineservice.Constants;
import com.example.vendingmachineservice.orderpayment.OrderPayment;
import com.example.vendingmachineservice.orderstatus.OrderStatus;
import com.example.vendingmachineservice.vendingmachine.VendingMachine;
import com.example.vendingmachineservice.vendingorderitem.VendingOrderItem;
import io.teaql.core.Audited;
import io.teaql.core.BaseEntity;
import io.teaql.core.EntityStatus;
import io.teaql.core.FrameworkInternal;
import io.teaql.core.RemoteInput;
import io.teaql.core.SmartList;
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
public class VendingOrder extends BaseEntity implements RemoteInput {
    public static String INTERNAL_TYPE = "VendingOrder";

    public static final String VENDING_MACHINE_PROPERTY = "vendingMachine";
    public static final String STATUS_PROPERTY = "status";
    public static final String TOTAL_AMOUNT_PROPERTY = "totalAmount";
    public static final String CREATE_TIME_PROPERTY = "createTime";
    public static final String UPDATE_TIME_PROPERTY = "updateTime";
    public static final String ORDER_PAYMENT_LIST_PROPERTY = "orderPaymentList";
    public static final String VENDING_ORDER_ITEM_LIST_PROPERTY = "vendingOrderItemList";
    private VendingMachine vendingMachine;
    private OrderStatus status;
    private BigDecimal totalAmount;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private SmartList<OrderPayment> orderPaymentList;
    private SmartList<VendingOrderItem> vendingOrderItemList;

    public VendingMachine getVendingMachine(){
        return this.vendingMachine;
    }
    public OrderStatus getStatus(){
        return this.status;
    }
    public BigDecimal getTotalAmount(){
        return this.totalAmount;
    }
    public LocalDateTime getCreateTime(){
        return this.createTime;
    }
    public LocalDateTime getUpdateTime(){
        return this.updateTime;
    }
    public SmartList<OrderPayment> getOrderPaymentList(){
        return this.orderPaymentList;
    }
    public SmartList<VendingOrderItem> getVendingOrderItemList(){
        return this.vendingOrderItemList;
    }
    public VendingOrder updateVendingMachine(VendingMachine vendingMachine){
        if(Objects.equals(this.vendingMachine, vendingMachine)){
            return this;
        }
        handleUpdate(VENDING_MACHINE_PROPERTY, getVendingMachine(), vendingMachine);
        this.vendingMachine = vendingMachine;
        return this;
    }
    protected VendingOrder updateStatus(OrderStatus status){
        if(Objects.equals(this.status, status)){
            return this;
        }
        handleUpdate(STATUS_PROPERTY, getStatus(), status);
        this.status = status;
        return this;
    }
    public VendingOrder updateTotalAmount(BigDecimal totalAmount){
        if(Objects.equals(this.totalAmount, totalAmount)){
            return this;
        }
        handleUpdate(TOTAL_AMOUNT_PROPERTY, getTotalAmount(), totalAmount);
        this.totalAmount = totalAmount;
        return this;
    }
    public VendingOrder updateCreateTime(LocalDateTime createTime){
        if(Objects.equals(this.createTime, createTime)){
            return this;
        }
        handleUpdate(CREATE_TIME_PROPERTY, getCreateTime(), createTime);
        this.createTime = createTime;
        return this;
    }
    public VendingOrder updateUpdateTime(LocalDateTime updateTime){
        if(Objects.equals(this.updateTime, updateTime)){
            return this;
        }
        handleUpdate(UPDATE_TIME_PROPERTY, getUpdateTime(), updateTime);
        this.updateTime = updateTime;
        return this;
    }
    public VendingOrder addOrderPayment(OrderPayment orderPayment){
        if (orderPayment == null){
            return this;
        }

        if(null == this.orderPaymentList){
            this.orderPaymentList = new SmartList<>();
        }

        this.orderPaymentList.add(orderPayment);
        orderPayment.cacheRelation(OrderPayment.VENDING_ORDER_PROPERTY, this);
        return this;
    }
    public VendingOrder addVendingOrderItem(VendingOrderItem vendingOrderItem){
        if (vendingOrderItem == null){
            return this;
        }

        if(null == this.vendingOrderItemList){
            this.vendingOrderItemList = new SmartList<>();
        }

        this.vendingOrderItemList.add(vendingOrderItem);
        vendingOrderItem.cacheRelation(VendingOrderItem.VENDING_ORDER_PROPERTY, this);
        return this;
    }
    public boolean isStatusPending(){
        return Objects.equals(getStatus(), Constants.ORDER_STATUS_PENDING);
    }

    public VendingOrder updateStatusToPending(){
        return updateStatus(Constants.ORDER_STATUS_PENDING);
    }
    public boolean isStatusPaid(){
        return Objects.equals(getStatus(), Constants.ORDER_STATUS_PAID);
    }

    public VendingOrder updateStatusToPaid(){
        return updateStatus(Constants.ORDER_STATUS_PAID);
    }
    public boolean isStatusCompleted(){
        return Objects.equals(getStatus(), Constants.ORDER_STATUS_COMPLETED);
    }

    public VendingOrder updateStatusToCompleted(){
        return updateStatus(Constants.ORDER_STATUS_COMPLETED);
    }
    public boolean isStatusCancelled(){
        return Objects.equals(getStatus(), Constants.ORDER_STATUS_CANCELLED);
    }

    public VendingOrder updateStatusToCancelled(){
        return updateStatus(Constants.ORDER_STATUS_CANCELLED);
    }

    public static VendingOrder refer(Long id){
        VendingOrder refer = new VendingOrder();
        refer.__internalSet("id", id);
        refer.set$status(EntityStatus.REFER);
        return refer;
    }
    @Override
    public String typeName(){
        return INTERNAL_TYPE;
    }

    public VendingOrder comment(String comment){
        this.setComment(comment);
        return this;
    }

    @Override
    @SuppressWarnings("unchecked")
    public Audited<VendingOrder> auditAs(String action) {
        return super.auditAs(action);
    }

    // ===== Framework Internal: generated switch dispatch =====
    @Override
    @FrameworkInternal
    public void __internalSet(String property, Object value) {
        switch (property) {
            case "vendingMachine": this.vendingMachine = (VendingMachine) value; break;

            case "status": this.status = (OrderStatus) value; break;

            case "totalAmount": this.totalAmount = (BigDecimal) value; break;

            case "createTime": this.createTime = (LocalDateTime) value; break;

            case "updateTime": this.updateTime = (LocalDateTime) value; break;

            case "orderPaymentList": this.orderPaymentList = (SmartList<OrderPayment>) value; break;
            case "vendingOrderItemList": this.vendingOrderItemList = (SmartList<VendingOrderItem>) value; break;
            default: super.__internalSet(property, value);
        }
    }

    @Override
    @FrameworkInternal
    public Object __internalGet(String property) {
        switch (property) {
            case "vendingMachine": return this.vendingMachine;
            case "status": return this.status;
            case "totalAmount": return this.totalAmount;
            case "createTime": return this.createTime;
            case "updateTime": return this.updateTime;
            case "orderPaymentList": return this.orderPaymentList;
            case "vendingOrderItemList": return this.vendingOrderItemList;
            default: return super.__internalGet(property);
        }
    }

}