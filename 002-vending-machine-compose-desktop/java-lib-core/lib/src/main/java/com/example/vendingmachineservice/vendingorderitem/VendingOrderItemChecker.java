package com.example.vendingmachineservice.vendingorderitem;

import com.example.vendingmachineservice.product.Product;
import com.example.vendingmachineservice.product.ProductChecker;
import com.example.vendingmachineservice.vendingorder.VendingOrder;
import com.example.vendingmachineservice.vendingorder.VendingOrderChecker;
import io.teaql.core.UserContext;
import io.teaql.core.checker.Checker;
import io.teaql.core.checker.ObjectLocation;
import java.math.BigDecimal;

public class VendingOrderItemChecker implements Checker<VendingOrderItem>{

    public String type(){
        return VendingOrderItem.INTERNAL_TYPE;
    }

    public void checkAndFix(UserContext _ctx, VendingOrderItem vendingOrderItem, ObjectLocation _parentLocation){
        if(needCheck(_ctx, vendingOrderItem)){
            markAsChecked(_ctx, vendingOrderItem);
            doCheck(_ctx, vendingOrderItem, _parentLocation);
        }
    }

    public void doCheck(UserContext _ctx, VendingOrderItem vendingOrderItem, ObjectLocation _parentLocation){
      if((vendingOrderItem == null)){
         return;
      }
      if(vendingOrderItem.newItem()){
      }else if(vendingOrderItem.updateItem()){
      }
      checkVendingOrder(_ctx, vendingOrderItem.getProperty(VendingOrderItem.VENDING_ORDER_PROPERTY), newLocation(_parentLocation, VendingOrderItem.VENDING_ORDER_PROPERTY));
      checkProduct(_ctx, vendingOrderItem.getProperty(VendingOrderItem.PRODUCT_PROPERTY), newLocation(_parentLocation, VendingOrderItem.PRODUCT_PROPERTY));
      checkQuantity(_ctx, vendingOrderItem.getProperty(VendingOrderItem.QUANTITY_PROPERTY), newLocation(_parentLocation, VendingOrderItem.QUANTITY_PROPERTY));
      checkPrice(_ctx, vendingOrderItem.getProperty(VendingOrderItem.PRICE_PROPERTY), newLocation(_parentLocation, VendingOrderItem.PRICE_PROPERTY));
      checkSubtotal(_ctx, vendingOrderItem.getProperty(VendingOrderItem.SUBTOTAL_PROPERTY), newLocation(_parentLocation, VendingOrderItem.SUBTOTAL_PROPERTY));
    }

    public void checkVendingOrder(UserContext _ctx, VendingOrder vendingOrder, ObjectLocation _parentLocation){
    requiredCheck(_ctx, _parentLocation, vendingOrder);
    if((vendingOrder == null)){
        return;
    }
    new VendingOrderChecker().checkAndFix(_ctx, vendingOrder, _parentLocation);
    }
    public void checkProduct(UserContext _ctx, Product product, ObjectLocation _parentLocation){
    requiredCheck(_ctx, _parentLocation, product);
    if((product == null)){
        return;
    }
    new ProductChecker().checkAndFix(_ctx, product, _parentLocation);
    }
    public void checkQuantity(UserContext _ctx, Integer quantity, ObjectLocation _parentLocation){
    requiredCheck(_ctx, _parentLocation, quantity);
    if((quantity == null)){
        return;
    }
    }
    public void checkPrice(UserContext _ctx, BigDecimal price, ObjectLocation _parentLocation){
    requiredCheck(_ctx, _parentLocation, price);
    if((price == null)){
        return;
    }
    }
    public void checkSubtotal(UserContext _ctx, BigDecimal subtotal, ObjectLocation _parentLocation){
    requiredCheck(_ctx, _parentLocation, subtotal);
    if((subtotal == null)){
        return;
    }
    }
}