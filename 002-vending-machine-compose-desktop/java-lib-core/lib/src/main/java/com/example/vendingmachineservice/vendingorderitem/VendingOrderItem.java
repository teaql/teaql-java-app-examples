package com.example.vendingmachineservice.vendingorderitem;

import com.example.vendingmachineservice.product.Product;
import com.example.vendingmachineservice.vendingorder.VendingOrder;
import io.teaql.core.Audited;
import io.teaql.core.BaseEntity;
import io.teaql.core.EntityStatus;
import io.teaql.core.FrameworkInternal;
import io.teaql.core.RemoteInput;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * [TEAQL AI WARNING]
 * TeaQL was explicitly designed to PREVENT AI hallucinations and random guessing.
 * DO NOT GUESS METHOD NAMES!
 * The methods listed below are the ONLY valid ways to interact with this entity.
 * If you encounter compilation errors (e.g., method not found), DO NOT guess another method name.
 * Read the method signatures in this file before proceeding.
 */
public class VendingOrderItem extends BaseEntity implements RemoteInput {
    public static String INTERNAL_TYPE = "VendingOrderItem";

    public static final String VENDING_ORDER_PROPERTY = "vendingOrder";
    public static final String PRODUCT_PROPERTY = "product";
    public static final String QUANTITY_PROPERTY = "quantity";
    public static final String PRICE_PROPERTY = "price";
    public static final String SUBTOTAL_PROPERTY = "subtotal";
    private VendingOrder vendingOrder;
    private Product product;
    private Integer quantity;
    private BigDecimal price;
    private BigDecimal subtotal;

    public VendingOrder getVendingOrder(){
        return this.vendingOrder;
    }
    public Product getProduct(){
        return this.product;
    }
    public Integer getQuantity(){
        return this.quantity;
    }
    public BigDecimal getPrice(){
        return this.price;
    }
    public BigDecimal getSubtotal(){
        return this.subtotal;
    }
    public VendingOrderItem updateVendingOrder(VendingOrder vendingOrder){
        if(Objects.equals(this.vendingOrder, vendingOrder)){
            return this;
        }
        handleUpdate(VENDING_ORDER_PROPERTY, getVendingOrder(), vendingOrder);
        this.vendingOrder = vendingOrder;
        return this;
    }
    public VendingOrderItem updateProduct(Product product){
        if(Objects.equals(this.product, product)){
            return this;
        }
        handleUpdate(PRODUCT_PROPERTY, getProduct(), product);
        this.product = product;
        return this;
    }
    public VendingOrderItem updateQuantity(Integer quantity){
        if(Objects.equals(this.quantity, quantity)){
            return this;
        }
        handleUpdate(QUANTITY_PROPERTY, getQuantity(), quantity);
        this.quantity = quantity;
        return this;
    }
    public VendingOrderItem updatePrice(BigDecimal price){
        if(Objects.equals(this.price, price)){
            return this;
        }
        handleUpdate(PRICE_PROPERTY, getPrice(), price);
        this.price = price;
        return this;
    }
    public VendingOrderItem updateSubtotal(BigDecimal subtotal){
        if(Objects.equals(this.subtotal, subtotal)){
            return this;
        }
        handleUpdate(SUBTOTAL_PROPERTY, getSubtotal(), subtotal);
        this.subtotal = subtotal;
        return this;
    }

    public static VendingOrderItem refer(Long id){
        VendingOrderItem refer = new VendingOrderItem();
        refer.__internalSet("id", id);
        refer.set$status(EntityStatus.REFER);
        return refer;
    }
    @Override
    public String typeName(){
        return INTERNAL_TYPE;
    }

    public VendingOrderItem comment(String comment){
        this.setComment(comment);
        return this;
    }

    @Override
    @SuppressWarnings("unchecked")
    public Audited<VendingOrderItem> auditAs(String action) {
        return super.auditAs(action);
    }

    // ===== Framework Internal: generated switch dispatch =====
    @Override
    @FrameworkInternal
    public void __internalSet(String property, Object value) {
        switch (property) {
            case "vendingOrder": this.vendingOrder = (VendingOrder) value; break;

            case "product": this.product = (Product) value; break;

            case "quantity": this.quantity = (Integer) value; break;

            case "price": this.price = (BigDecimal) value; break;

            case "subtotal": this.subtotal = (BigDecimal) value; break;

            default: super.__internalSet(property, value);
        }
    }

    @Override
    @FrameworkInternal
    public Object __internalGet(String property) {
        switch (property) {
            case "vendingOrder": return this.vendingOrder;
            case "product": return this.product;
            case "quantity": return this.quantity;
            case "price": return this.price;
            case "subtotal": return this.subtotal;
            default: return super.__internalGet(property);
        }
    }

}