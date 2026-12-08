#! /bin/bash

CLASS_PATH="target/LibraryProject-1.0-SNAPSHOT.jar"
MAIN_CLASS="se.yrgo.ui.Main"

echo "Building..."
mvn clean install
mvn javadoc:javadoc
echo "Building completed."

java -cp  $CLASS_PATH $MAIN_CLASS




