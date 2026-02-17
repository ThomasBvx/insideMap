#! /bin/bash
rm -rf classes/*
javac -classpath ./classes -sourcepath ./src -d ./classes $(find ./src -name "*.java")
java -classpath classes Main