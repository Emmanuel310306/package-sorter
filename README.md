# Package Sorting Simulator

A small Java console app that sorts parcels into chutes by destination and reports how full each chute is.

## Features
- Sorts to Chennai, Bengaluru or Hyderabad
- Sends unknown destinations and overflow (more than 5 per chute) to a reject chute
- Shows a fill-level report on exit

## Run
Requires Java 17 or newer.

    javac -d out src/*.java
    java -cp out Main
