
package com.teaql.ordertenantsubqueries.lineinspection;

import com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform;
import com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatformChecker;
import com.teaql.ordertenantsubqueries.orderline.OrderLine;
import com.teaql.ordertenantsubqueries.orderline.OrderLineChecker;
import io.teaql.core.UserContext;
import io.teaql.core.checker.Checker;
import io.teaql.core.checker.ObjectLocation;

public class LineInspectionChecker implements Checker<LineInspection>{

    public String type(){
        return LineInspection.INTERNAL_TYPE;
    }

    public void checkAndFix(UserContext _context, LineInspection lineInspection, ObjectLocation _parentLocation){
        if(needCheck(_context, lineInspection)){
            markAsChecked(_context, lineInspection);
            doCheck(_context, lineInspection, _parentLocation);
        }
    }

    public void doCheck(UserContext _context, LineInspection lineInspection, ObjectLocation _parentLocation){
      if((lineInspection == null)){
         return;
      }
      boolean _contextFixEligible = needContextFix(_context, lineInspection);
      if(lineInspection.needPersist()){
      }
      if(lineInspection.newItem()){
      }else if(lineInspection.updateItem()){
        if(!lineInspection.isPropertyLoaded("result_code")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "result_code"), "Mutation requires a fully loaded entity");
        }
        if(!lineInspection.isPropertyLoaded("order_line")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "order_line"), "Mutation requires a fully loaded entity");
        }
        if(!lineInspection.isPropertyLoaded("commerce_platform")){
           invalidTypeCheck(_context, newLocation(_parentLocation, "commerce_platform"), "Mutation requires a fully loaded entity");
        }

      }
      checkResultCode(_context, lineInspection.getProperty(LineInspection.RESULT_CODE_PROPERTY), newLocation(_parentLocation, "result_code"));
      checkOrderLine(_context, lineInspection.getProperty(LineInspection.ORDER_LINE_PROPERTY), newLocation(_parentLocation, "order_line"));
      checkCommercePlatform(_context, lineInspection.getProperty(LineInspection.COMMERCE_PLATFORM_PROPERTY), newLocation(_parentLocation, "commerce_platform"));
    }

    public void checkResultCode(UserContext _context, String resultCode, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, resultCode);
    if((resultCode == null)){
        return;
    }
    maxStringCheck(_context, _parentLocation, 100, resultCode);

    }
    public void checkOrderLine(UserContext _context, OrderLine orderLine, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, orderLine);
    if((orderLine == null)){
        return;
    }
    new OrderLineChecker().checkAndFix(_context, orderLine, _parentLocation);
    }
    public void checkCommercePlatform(UserContext _context, CommercePlatform commercePlatform, ObjectLocation _parentLocation){
    requiredCheck(_context, _parentLocation, commercePlatform);
    if((commercePlatform == null)){
        return;
    }
    new CommercePlatformChecker().checkAndFix(_context, commercePlatform, _parentLocation);
    }
}