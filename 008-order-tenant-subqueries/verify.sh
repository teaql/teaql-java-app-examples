#!/usr/bin/env bash
set -euo pipefail

example=$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")" && pwd)
scratch=$(mktemp -d "${TMPDIR:-/tmp}/teaql-order-tenant.XXXXXXXX")
trap 'result=$?; trap - EXIT; rm -rf -- "$scratch"; exit "$result"' EXIT
cp -R "$example/java-app-console" "$scratch/workspace"

# Use only public dependency repositories. Maven install below writes to the
# local cache; the runner never invokes deployment.
printf '<settings/>\n' > "$scratch/global-settings.xml"
cat > "$scratch/user-settings.xml" <<'EOF'
<settings>
  <mirrors>
    <mirror>
      <id>example-central</id>
      <url>https://repo.maven.apache.org/maven2</url>
      <mirrorOf>aliyun-public,central</mirrorOf>
    </mirror>
    <mirror>
      <id>example-teaql-releases</id>
      <url>https://maven.teaql.io/repository/maven-releases/</url>
      <mirrorOf>teaql,TEAQL,TEAQL-snapshots</mirrorOf>
    </mirror>
  </mirrors>
</settings>
EOF
local_repo=${TEAQL_EXAMPLE_MAVEN_CACHE:-"$scratch/maven"}
maven=(mvn -B -ntp -C -s "$scratch/user-settings.xml" -gs "$scratch/global-settings.xml"
    "-Dmaven.repo.local=$local_repo")
cd -- "$scratch/workspace"
export TEAQL_LOG_ENDPOINT="$scratch/runtime.log"
"${maven[@]}" -f lib/pom.xml -DskipTests install
"${maven[@]}" compile org.codehaus.mojo:exec-maven-plugin:3.5.0:java \
    -Dexec.mainClass=com.teaql.ordertenantsubqueries.App \
    "-Dexec.args=--teaql.datasource.url=jdbc:sqlite:$scratch/orders.sqlite"
