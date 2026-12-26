#!/usr/bin/env sh
set -eu
cd "$(dirname "$0")/.."
mkdir -p target/local
if command -v javac >/dev/null 2>&1; then
  javac --release 17 -Xlint:all -Werror -d target/local src/main/java/campusenroll/*.java src/test/java/campusenroll/RegistrationScenarios.java src/test/java/campusenroll/StandaloneTests.java
else
  java -m jdk.compiler/com.sun.tools.javac.Main -Xlint:all -Werror -d target/local src/main/java/campusenroll/*.java src/test/java/campusenroll/RegistrationScenarios.java src/test/java/campusenroll/StandaloneTests.java
fi
echo "Compiler lint: PASS (-Xlint:all -Werror)"
java -cp target/local campusenroll.StandaloneTests
