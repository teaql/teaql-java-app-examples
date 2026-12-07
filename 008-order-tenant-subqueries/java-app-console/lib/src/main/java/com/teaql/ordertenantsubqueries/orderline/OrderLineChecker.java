
package com.teaql.ordertenantsubqueries.orderline;

import com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform;
import com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatformChecker;
import com.teaql.ordertenantsubqueries.customerorder.CustomerOrder;
import com.teaql.ordertenantsubqueries.customerorder.CustomerOrderChecker;
import com.teaql.ordertenantsubqueries.lineinspection.LineInspection;
import com.teaql.ordertenantsubqueries.lineinspection.LineInspectionChecker;
import io.teaql.core.UserContext;
import io.teaql.core.checker.Checker;
import io.teaql.core.checker.ObjectLocation;

public class OrderLineChecker implements Checker<OrderLine>{

    public String type(){
        return OrderLine.INTERNAL_TYPE;
    }

    public void checkAndFix(UserContext _context, OrderLine orderLine, ObjectLocation _parentLocation){
        if(needCheck(_context, orderLine)){
            markAsChecked(_context, orderLine);
            doCheck(_context, orderLine, _parentLocation);
        }
    }

    public void doCheck(UserContext _context, OrderLine orderLine, ObjectLocation _parentLocation){
      if((orderLine == null)){
         return;
      }
      boolean _contextFixEligible = needContextFix(_context, orderLine);
      if(orderLine.needPersist()){
      }
      if(orderLine.newItem()){
      }else if(orderLine.updateItem()){
        if(!orderLine.isPropertyLoaded("sku")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "sku"), "Mutation requires a fully loaded entity");
        }
        if(!orderLine.isPropertyLoaded("customer_order")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "customer_order"), "Mutation requires a fully loaded entity");
        }
        if(!orderLine.isPropertyLoaded("commerce_platform")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "commerce_platform"), "Mutation requires a fully loaded entity");
        }

      }
      checkSku(_context, orderLine.getProperty(OrderLine.SKU_PROPERTY), newLocation(_parentLocation, "sku"));
      checkCustomerOrder(_context, orderLine.getProperty(OrderLine.CUSTOMER_ORDER_PROPERTY), newLocation(_parentLocation, "customer_order"));
      checkCommercePlatform(_context, orderLine.getProperty(OrderLine.COMMERCE_PLATFORM_PROPERTY), newLocation(_parentLocation, "commerce_platform"));
      for(int i = 0; orderLine.getLineInspectionList() != null && i < orderLine.getLineInspectionList().size(); i++){
         LineInspection lineInspection = orderLine.getLineInspectionList().get(i);
         new LineInspectionChecker().checkAndFix(_context, lineInspection, newLocation(_parentLocation, "line_inspection_list", i));
      }
    }

    public void checkSku(UserContext _context, String sku, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, sku);
    if((sku == null)){
        return;
    }
    maxStringCheck(_context, _parentLocation, 100, sku);

    }
    public void checkCustomerOrder(UserContext _context, CustomerOrder customerOrder, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, customerOrder);
    if((customerOrder == null)){
        return;
    }
    new CustomerOrderChecker().checkAndFix(_context, customerOrder, _parentLocation);
    }
    public void checkCommercePlatform(UserContext _context, CommercePlatform commercePlatform, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, commercePlatform);
    if((commercePlatform == null)){
        return;
    }
    new CommercePlatformChecker().checkAndFix(_context, commercePlatform, _parentLocation);
    }
}