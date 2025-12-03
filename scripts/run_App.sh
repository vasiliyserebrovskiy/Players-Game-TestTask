#!/bin/bash

cd "$(dirname "$0")"

cd ..

mvn clean compile exec:java -Dexec.mainClass="com.sitool.App"

echo "Press Enter to continue..."
read