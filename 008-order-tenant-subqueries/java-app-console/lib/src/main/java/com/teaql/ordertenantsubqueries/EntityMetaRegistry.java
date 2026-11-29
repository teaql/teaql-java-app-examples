
package com.teaql.ordertenantsubqueries;

import io.teaql.core.FieldLayout;
import io.teaql.core.meta.EntityDescriptor;
import io.teaql.core.meta.EntityMetaAssembler;
import io.teaql.core.meta.EntityMetaFactory;
import io.teaql.core.meta.PropertyDescriptor;

public class EntityMetaRegistry implements EntityMetaAssembler {
  private EntityMetaFactory $factory;

  @Override
  public void assemble(EntityMetaFactory factory) {
    this.$factory = factory;
    registerCommercePlatform();
    registerCustomerOrder();
    registerOrderLine();
    registerLineInspection();
  }
  private void registerCommercePlatform() {
      FieldLayout.installGenerated(com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform.__TEAQL_FIELD_LAYOUT);
      EntityDescriptor entityDescriptor = new EntityDescriptor();
      entityDescriptor.setType(com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform.INTERNAL_TYPE);
      entityDescriptor.setTargetType(com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform.class);
      entityDescriptor.setEntitySupplier(com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform::new);
      entityDescriptor.setAuditMaskFields(java.util.List.of());
      PropertyDescriptor id = 
      entityDescriptor.addSimpleProperty(com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform.ID_PROPERTY, Long.class)
      ;
      PropertyDescriptor name = 
      entityDescriptor.addSimpleProperty(com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform.NAME_PROPERTY, String.class)
      ;
      PropertyDescriptor tenantKey = 
      entityDescriptor.addSimpleProperty(com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform.TENANT_KEY_PROPERTY, String.class)
      ;
      PropertyDescriptor version = 
      entityDescriptor.addSimpleProperty(com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform.VERSION_PROPERTY, Long.class)
      ;
      entityDescriptor.findProperty(com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform.ID_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform.ID_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("sqlType", "BIGINT")

      .with("isId", "true")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform.NAME_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform.NAME_PROPERTY).with("isPassword", "false")

      .with("max", "100")

      .with("isVersion", "false")

      .with("javaType", "java.lang.String")

      .with("candidates", "Cedar")

      .with("sqlType", "VARCHAR(<max>)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("isString", "true")

      .with("isDate", "false")

      .with("graphqlType", "String")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform.TENANT_KEY_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform.TENANT_KEY_PROPERTY).with("isPassword", "false")

      .with("max", "100")

      .with("isVersion", "false")

      .with("javaType", "java.lang.String")

      .with("candidates", "TENANT-A")

      .with("sqlType", "VARCHAR(<max>)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("isString", "true")

      .with("isDate", "false")

      .with("graphqlType", "String")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform.VERSION_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform.VERSION_PROPERTY).with("isPassword", "false")

      .with("isVersion", "true")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("sqlType", "BIGINT")

      .with("isId", "false")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      $factory.register(entityDescriptor);
  }
  private void registerCustomerOrder() {
      FieldLayout.installGenerated(com.teaql.ordertenantsubqueries.customerorder.CustomerOrder.__TEAQL_FIELD_LAYOUT);
      EntityDescriptor entityDescriptor = new EntityDescriptor();
      entityDescriptor.setType(com.teaql.ordertenantsubqueries.customerorder.CustomerOrder.INTERNAL_TYPE);
      entityDescriptor.setTargetType(com.teaql.ordertenantsubqueries.customerorder.CustomerOrder.class);
      entityDescriptor.setEntitySupplier(com.teaql.ordertenantsubqueries.customerorder.CustomerOrder::new);
      entityDescriptor.setAuditMaskFields(java.util.List.of());
      PropertyDescriptor id = 
      entityDescriptor.addSimpleProperty(com.teaql.ordertenantsubqueries.customerorder.CustomerOrder.ID_PROPERTY, Long.class)
      ;
      PropertyDescriptor orderNumber = 
      entityDescriptor.addSimpleProperty(com.teaql.ordertenantsubqueries.customerorder.CustomerOrder.ORDER_NUMBER_PROPERTY, String.class)
      ;
      PropertyDescriptor commercePlatform = 
      entityDescriptor.addObjectProperty($factory, com.teaql.ordertenantsubqueries.customerorder.CustomerOrder.COMMERCE_PLATFORM_PROPERTY, com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform.INTERNAL_TYPE, com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform.CUSTOMER_ORDER_LIST_PROPERTY, com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform.class)
      ;
      PropertyDescriptor version = 
      entityDescriptor.addSimpleProperty(com.teaql.ordertenantsubqueries.customerorder.CustomerOrder.VERSION_PROPERTY, Long.class)
      ;
      entityDescriptor.findProperty(com.teaql.ordertenantsubqueries.customerorder.CustomerOrder.ID_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.teaql.ordertenantsubqueries.customerorder.CustomerOrder.ID_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("sqlType", "BIGINT")

      .with("isId", "true")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.teaql.ordertenantsubqueries.customerorder.CustomerOrder.ORDER_NUMBER_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.teaql.ordertenantsubqueries.customerorder.CustomerOrder.ORDER_NUMBER_PROPERTY).with("isPassword", "false")

      .with("max", "100")

      .with("isVersion", "false")

      .with("javaType", "java.lang.String")

      .with("sqlType", "VARCHAR(<max>)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("isString", "true")

      .with("isDate", "false")

      .with("graphqlType", "String")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.teaql.ordertenantsubqueries.customerorder.CustomerOrder.COMMERCE_PLATFORM_PROPERTY).with("required", "true");

      entityDescriptor.findProperty(com.teaql.ordertenantsubqueries.customerorder.CustomerOrder.VERSION_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.teaql.ordertenantsubqueries.customerorder.CustomerOrder.VERSION_PROPERTY).with("isPassword", "false")

      .with("isVersion", "true")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("sqlType", "BIGINT")

      .with("isId", "false")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      $factory.register(entityDescriptor);
  }
  private void registerOrderLine() {
      FieldLayout.installGenerated(com.teaql.ordertenantsubqueries.orderline.OrderLine.__TEAQL_FIELD_LAYOUT);
      EntityDescriptor entityDescriptor = new EntityDescriptor();
      entityDescriptor.setType(com.teaql.ordertenantsubqueries.orderline.OrderLine.INTERNAL_TYPE);
      entityDescriptor.setTargetType(com.teaql.ordertenantsubqueries.orderline.OrderLine.class);
      entityDescriptor.setEntitySupplier(com.teaql.ordertenantsubqueries.orderline.OrderLine::new);
      entityDescriptor.setAuditMaskFields(java.util.List.of());
      PropertyDescriptor id = 
      entityDescriptor.addSimpleProperty(com.teaql.ordertenantsubqueries.orderline.OrderLine.ID_PROPERTY, Long.class)
      ;
      PropertyDescriptor sku = 
      entityDescriptor.addSimpleProperty(com.teaql.ordertenantsubqueries.orderline.OrderLine.SKU_PROPERTY, String.class)
      ;
      PropertyDescriptor customerOrder = 
      entityDescriptor.addObjectProperty($factory, com.teaql.ordertenantsubqueries.orderline.OrderLine.CUSTOMER_ORDER_PROPERTY, com.teaql.ordertenantsubqueries.customerorder.CustomerOrder.INTERNAL_TYPE, com.teaql.ordertenantsubqueries.customerorder.CustomerOrder.ORDER_LINE_LIST_PROPERTY, com.teaql.ordertenantsubqueries.customerorder.CustomerOrder.class)
      ;
      PropertyDescriptor commercePlatform = 
      entityDescriptor.addObjectProperty($factory, com.teaql.ordertenantsubqueries.orderline.OrderLine.COMMERCE_PLATFORM_PROPERTY, com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform.INTERNAL_TYPE, com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform.ORDER_LINE_LIST_PROPERTY, com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform.class)
      ;
      PropertyDescriptor version = 
      entityDescriptor.addSimpleProperty(com.teaql.ordertenantsubqueries.orderline.OrderLine.VERSION_PROPERTY, Long.class)
      ;
      entityDescriptor.findProperty(com.teaql.ordertenantsubqueries.orderline.OrderLine.ID_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.teaql.ordertenantsubqueries.orderline.OrderLine.ID_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("sqlType", "BIGINT")

      .with("isId", "true")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.teaql.ordertenantsubqueries.orderline.OrderLine.SKU_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.teaql.ordertenantsubqueries.orderline.OrderLine.SKU_PROPERTY).with("isPassword", "false")

      .with("max", "100")

      .with("isVersion", "false")

      .with("javaType", "java.lang.String")

      .with("sqlType", "VARCHAR(<max>)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("isString", "true")

      .with("isDate", "false")

      .with("graphqlType", "String")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.teaql.ordertenantsubqueries.orderline.OrderLine.CUSTOMER_ORDER_PROPERTY).with("required", "true");

      entityDescriptor.findProperty(com.teaql.ordertenantsubqueries.orderline.OrderLine.COMMERCE_PLATFORM_PROPERTY).with("required", "true");

      entityDescriptor.findProperty(com.teaql.ordertenantsubqueries.orderline.OrderLine.VERSION_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.teaql.ordertenantsubqueries.orderline.OrderLine.VERSION_PROPERTY).with("isPassword", "false")

      .with("isVersion", "true")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("sqlType", "BIGINT")

      .with("isId", "false")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      $factory.register(entityDescriptor);
  }
  private void registerLineInspection() {
      FieldLayout.installGenerated(com.teaql.ordertenantsubqueries.lineinspection.LineInspection.__TEAQL_FIELD_LAYOUT);
      EntityDescriptor entityDescriptor = new EntityDescriptor();
      entityDescriptor.setType(com.teaql.ordertenantsubqueries.lineinspection.LineInspection.INTERNAL_TYPE);
      entityDescriptor.setTargetType(com.teaql.ordertenantsubqueries.lineinspection.LineInspection.class);
      entityDescriptor.setEntitySupplier(com.teaql.ordertenantsubqueries.lineinspection.LineInspection::new);
      entityDescriptor.setAuditMaskFields(java.util.List.of());
      PropertyDescriptor id = 
      entityDescriptor.addSimpleProperty(com.teaql.ordertenantsubqueries.lineinspection.LineInspection.ID_PROPERTY, Long.class)
      ;
      PropertyDescriptor resultCode = 
      entityDescriptor.addSimpleProperty(com.teaql.ordertenantsubqueries.lineinspection.LineInspection.RESULT_CODE_PROPERTY, String.class)
      ;
      PropertyDescriptor orderLine = 
      entityDescriptor.addObjectProperty($factory, com.teaql.ordertenantsubqueries.lineinspection.LineInspection.ORDER_LINE_PROPERTY, com.teaql.ordertenantsubqueries.orderline.OrderLine.INTERNAL_TYPE, com.teaql.ordertenantsubqueries.orderline.OrderLine.LINE_INSPECTION_LIST_PROPERTY, com.teaql.ordertenantsubqueries.orderline.OrderLine.class)
      ;
      PropertyDescriptor commercePlatform = 
      entityDescriptor.addObjectProperty($factory, com.teaql.ordertenantsubqueries.lineinspection.LineInspection.COMMERCE_PLATFORM_PROPERTY, com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform.INTERNAL_TYPE, com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform.LINE_INSPECTION_LIST_PROPERTY, com.teaql.ordertenantsubqueries.commerceplatform.CommercePlatform.class)
      ;
      PropertyDescriptor version = 
      entityDescriptor.addSimpleProperty(com.teaql.ordertenantsubqueries.lineinspection.LineInspection.VERSION_PROPERTY, Long.class)
      ;
      entityDescriptor.findProperty(com.teaql.ordertenantsubqueries.lineinspection.LineInspection.ID_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.teaql.ordertenantsubqueries.lineinspection.LineInspection.ID_PROPERTY).with("isPassword", "false")

      .with("isVersion", "false")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("sqlType", "BIGINT")

      .with("isId", "true")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.teaql.ordertenantsubqueries.lineinspection.LineInspection.RESULT_CODE_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.teaql.ordertenantsubqueries.lineinspection.LineInspection.RESULT_CODE_PROPERTY).with("isPassword", "false")

      .with("max", "100")

      .with("isVersion", "false")

      .with("javaType", "java.lang.String")

      .with("sqlType", "VARCHAR(<max>)")

      .with("isId", "false")

      .with("isBool", "false")

      .with("isBaseEntityField", "false")

      .with("isNumber", "false")

      .with("isString", "true")

      .with("isDate", "false")

      .with("graphqlType", "String")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      entityDescriptor.findProperty(com.teaql.ordertenantsubqueries.lineinspection.LineInspection.ORDER_LINE_PROPERTY).with("required", "true");

      entityDescriptor.findProperty(com.teaql.ordertenantsubqueries.lineinspection.LineInspection.COMMERCE_PLATFORM_PROPERTY).with("required", "true");

      entityDescriptor.findProperty(com.teaql.ordertenantsubqueries.lineinspection.LineInspection.VERSION_PROPERTY).with("required", "true");
      entityDescriptor.findProperty(com.teaql.ordertenantsubqueries.lineinspection.LineInspection.VERSION_PROPERTY).with("isPassword", "false")

      .with("isVersion", "true")

      .with("oracle_sqlType", "number(11)")

      .with("javaType", "java.lang.Long")

      .with("sqlType", "BIGINT")

      .with("isId", "false")

      .with("isBaseEntityField", "true")

      .with("isBool", "false")

      .with("isNumber", "false")

      .with("isString", "false")

      .with("isDate", "false")

      .with("snowflake_sqlType", "number")

      .with("graphqlType", "Long")

      .with("isTime", "false")

      .with("isText", "false")
      ;

      $factory.register(entityDescriptor);
  }
}