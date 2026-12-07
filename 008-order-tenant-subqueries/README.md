# Which purchase orders have held inspections?

Cedar and Harbor both use purchase order number `PO-42`. A synthetic fixture
also links a Harbor inspection to a Cedar-owned line and links a Harbor-owned
line to Cedar's order. The receiving screen must give each buyer an accurate
answer without disclosing the other tenant's lines or inspections.

Run from the repository root with Java 21, Maven, and access to the public
dependency repositories:

```sh
bash 008-order-tenant-subqueries/verify.sh
```

| Trusted session | Inspection filter | Visible lines | Related count | Exists |
| --- | --- | ---: | ---: | --- |
| Cedar | HOLD | 0 | 0 | false |
| Cedar | CLEARED | 1 | 1 | true |
| Harbor | HOLD | 1 | 1 | true |

Start with the [domain model](models/model.xml) and the
[application query](java-app-console/src/main/java/com/teaql/ordertenantsubqueries/TenantSubqueries.java).
The workspace binds the tenant from a server-side session and applies it
at the order, line, and inspection levels. The typed TeaQL requests load
two relation levels and compute the related count and existence. The
SQLite SQL for the existence request uses nested `IN (SELECT ...)`.

The verifier prints the executed SQL with synthetic bind values. It checks
denial before SQL for forged or missing scope, and calibrates the test by
omitting one inspection predicate in a private fixture call. In that control
Cedar sees one match for `HOLD`. The result qualifies the application-owned
scope adapter on Java 6.4.0 and SQLite. The runtime provides the typed
query and SQL execution APIs.

The generated library is retained under `java-app-console/lib`. The script
compiles a disposable copy, installs only into its local Maven cache, and
removes the build and database after the check. See [generation.json](generation.json)
for the model, generator, and dependency provenance. The
[verification output](evidence/verification.txt) records the JDBC statements
and assertions from a fresh run.
