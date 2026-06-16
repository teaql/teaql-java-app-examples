# 项目与框架反射使用情况清单 (Reflection Usage Analysis)

本项目由于采用了 **TeaQL** 强类型生成式实体以及 **Spring Boot 4.1 AOT (Ahead-of-Time)** 静态预编译技术，已经在极大程度上避免了运行时的动态反射（从而大幅降低了常驻内存并极大提升了启动速度）。

但在系统底层引导和数据层面的通用序列化等环节，仍然依赖 Java 的反射机制。以下是本项目以及底层 TeaQL 框架使用到反射的详细清单（该清单数据来源于 GraalVM AOT 阶段在 `reachability-metadata.json` 中自动收集的可达性元数据）。

## 1. 启动入口的反射调用 (Spring AOT Bootstrapping)
这是由于开启 Native Image 后，引导程序发生了变化，从而产生了不可避免的反射。
* **位置**：`org.springframework.boot.SpringApplication.addAotGeneratedInitializerIfNecessary()`
* **机制与作用**：当 Spring Boot 检测到处于 Native AOT 模式下时，它会动态拼接当前启动类的名字并追加 `__ApplicationContextInitializer` 后缀（本项目中为 `com.example.vendingmachineservice.App__ApplicationContextInitializer`），然后利用 `Class.forName(...)` 反射加载该类。
* **目的**：加载我们在编译期提前扫描和组装好的静态 Bean 注入配置类，从而跳过运行时的包扫描。

## 2. TeaQL 底层 - 元数据工厂与核心注册表初始化
为了保证框架对任意项目的普适性，TeaQL 不能在核心包里硬编码具体的业务实体结构，必须在启动时通过反射进行装配。
* **涉及类**：
  - `io.teaql.core.meta.EntityMetaFactory`
  - `io.teaql.core.DataServiceRegistry`
* **使用场景**：在项目启动时（例如 `SchemaStartupListener` 生命周期内），TeaQL 框架会利用反射加载该工程生成的实体数据字典、关联关系定义以及核心服务注册表，用于在内存中构建用于约束验证和级联保存的对象图关系。

## 3. TeaQL 底层 - SQL 适配层与执行器发现 (SPI 机制)
TeaQL 在设计上完全解耦了具体的数据库连接池和 JDBC 执行器实现，因此必须依靠反射来动态挂载可用的数据库方言和执行方。
* **涉及类**：
  - `io.teaql.dataservice.sql.SqlExecutionAdapter`
  - `io.teaql.provider.springjdbc.SpringJdbcSqlExecutor`
* **使用场景**：利用反射动态发现并实例化当前容器环境下的执行引擎。本项目依赖的是基于 Spring JDBC 的执行器，因此框架会在初始化阶段用反射创建 `SpringJdbcSqlExecutor`。

## 4. TeaQL 数据结构与 Jackson 序列化映射
在执行复杂查询的返回，以及向前端输出 JSON 的过程中，由于缺乏硬编码的字段定义，底层会借助反射去操作属性。
* **涉及基类**：
  - `io.teaql.core.BaseEntity`
  - `io.teaql.core.SmartList`
  - `io.teaql.core.AggregationItem`
  - `io.teaql.core.AggregationResult`
* **使用场景**：
  - **ResultSet 动态映射**：虽然单表查询 TeaQL 采用了生成代码（无反射），但在处理一些动态列的聚合查询（如 `AggregationResult`、`AggregationItem`）时，需要用反射将 JDBC `ResultSet` 中的列映射到对象实例中。
  - **响应渲染 (Jackson)**：当我们在 Controller 中将 `SmartList`（比如贩卖机列表）封装在 `WebResponse` 中返回给前端时，底层的 Jackson 库会自动通过反射读取 `BaseEntity` 内部嵌套字典的 Getter 和 Setter 去渲染 JSON。

---

> **💡 开发者提示 (针对 Native Image)**
> 由于上述操作均处于**封闭世界假设**（Closed World Assumption）的监控盲区（GraalVM 静态扫描无法通过代码流跟踪到这些类的调用），因此必须要确保底层框架正确生成了 `reachability-metadata.json`（反射白名单），否则这些类在打出 Native 包时会被视为**死代码 (Dead Code)** 剔除，导致运行时报错。
