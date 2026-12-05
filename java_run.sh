#!/bin/bash
javac -cp ".:Lib/*" ./Utils/*.java

java -cp ".:Lib/*" Utils.OpenConnection