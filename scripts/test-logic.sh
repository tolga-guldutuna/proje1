#!/usr/bin/env sh
# Runs the plain Java logic tests without the Android SDK. Needs a JDK (8 or newer) and Maven.
set -eu
cd "$(dirname "$0")/.."
out=build/logic-tests
mkdir -p "$out/lib" "$out/classes"
for artifact in junit:junit:4.12 org.hamcrest:hamcrest-core:1.3; do
  mvn -B -ntp -q dependency:copy -Dartifact="$artifact" -DoutputDirectory="$PWD/$out/lib"
done
javac -encoding UTF-8 -cp "$out/lib/junit-4.12.jar" -d "$out/classes" \
  app/src/main/java/com/example/tolga/mortgagagag/Mortgage.java \
  app/src/test/java/com/example/tolga/mortgagagag/MortgageTest.java
java -cp "$out/classes:$out/lib/junit-4.12.jar:$out/lib/hamcrest-core-1.3.jar" org.junit.runner.JUnitCore com.example.tolga.mortgagagag.MortgageTest
