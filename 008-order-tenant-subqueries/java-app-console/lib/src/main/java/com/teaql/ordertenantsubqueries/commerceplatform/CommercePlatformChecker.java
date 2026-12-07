
package com.teaql.ordertenantsubqueries.commerceplatform;

import com.teaql.ordertenantsubqueries.customerorder.CustomerOrder;
import com.teaql.ordertenantsubqueries.customerorder.CustomerOrderChecker;
import com.teaql.ordertenantsubqueries.lineinspection.LineInspection;
import com.teaql.ordertenantsubqueries.lineinspection.LineInspectionChecker;
import com.teaql.ordertenantsubqueries.orderline.OrderLine;
import com.teaql.ordertenantsubqueries.orderline.OrderLineChecker;
import io.teaql.core.UserContext;
import io.teaql.core.checker.Checker;
import io.teaql.core.checker.ObjectLocation;

public class CommercePlatformChecker implements Checker<CommercePlatform>{

    public String type(){
        return CommercePlatform.INTERNAL_TYPE;
    }

    public void checkAndFix(UserContext _context, CommercePlatform commercePlatform, ObjectLocation _parentLocation){
        if(needCheck(_context, commercePlatform)){
            markAsChecked(_context, commercePlatform);
            doCheck(_context, commercePlatform, _parentLocation);
        }
    }

    public void doCheck(UserContext _context, CommercePlatform commercePlatform, ObjectLocation _parentLocation){
      if((commercePlatform == null)){
         return;
      }
      boolean _contextFixEligible = needContextFix(_context, commercePlatform);
      if(commercePlatform.needPersist()){
      }
      if(commercePlatform.newItem()){
      }else if(commercePlatform.updateItem()){
        if(!commercePlatform.isPropertyLoaded("name")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "name"), "Mutation requires a fully loaded entity");
        }
        if(!commercePlatform.isPropertyLoaded("tenant_key")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "tenant_key"), "Mutation requires a fully loaded entity");
        }

      }
      checkName(_context, commercePlatform.getProperty(CommercePlatform.NAME_PROPERTY), newLocation(_parentLocation, "name"));
      checkTenantKey(_context, commercePlatform.getProperty(CommercePlatform.TENANT_KEY_PROPERTY), newLocation(_parentLocation, "tenant_key"));
      for(int i = 0; commercePlatform.getCustomerOrderList() != null && i < commercePlatform.getCustomerOrderList().size(); i++){
         CustomerOrder customerOrder = commercePlatform.getCustomerOrderList().get(i);
         new CustomerOrderChecker().checkAndFix(_context, customerOrder, newLocation(_parentLocation, "customer_order_list", i));
      }
      for(int i = 0; commercePlatform.getOrderLineList() != null && i < commercePlatform.getOrderLineList().size(); i++){
         OrderLine orderLine = commercePlatform.getOrderLineList().get(i);
         new OrderLineChecker().checkAndFix(_context, orderLine, newLocation(_parentLocation, "order_line_list", i));
      }
      for(int i = 0; commercePlatform.getLineInspectionList() != null && i < commercePlatform.getLineInspectionList().size(); i++){
         LineInspection lineInspection = commercePlatform.getLineInspectionList().get(i);
         new LineInspectionChecker().checkAndFix(_context, lineInspection, newLocation(_parentLocation, "line_inspection_list", i));
      }
    }

    public void checkName(UserContext _context, String name, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, name);
    if((name == null)){
        return;
    }
    maxStringCheck(_context, _parentLocation, 100, name);

    }
    public void checkTenantKey(UserContext _context, String tenantKey, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, tenantKey);
    if((tenantKey == null)){
        return;
    }
    maxStringCheck(_context, _parentLocation, 100, tenantKey);

    }
}