# Petri Lab - Assignment 1

## 1. Project Description

This program simulates microbes in a Petri dish.
Microbes eat food, use energy, reproduce and die.
The simulation runs for eight ticks.
The program also checks the results using tests.

## 2. How to Compile and Run

Compile:

```bash
javac -d out src/*.java
```

Run the program:

```bash
java -cp out Main
```

Run the tests:

```bash
java -cp out PetriTests
```

## 3. Screenshots

### Simulation Start

![Simulation Start](docs/screenshots/simulation_start.png)

### Simulation End

![Simulation End](docs/screenshots/simulation_end.png)

### Test Results

![Tests](docs/screenshots/tests.png)

Passed: 17
Failed: 0

### IntelliJ IDEA Simulation

![IntelliJ Main](docs/screenshots/intellij_main.png)

### IntelliJ IDEA Tests

![IntelliJ Tests](docs/screenshots/intellij_tests.png)


### Class Diagram

![Class Diagram](docs/classes.png)

## 4. Reflection

### Why are there no setters for species, energy and generation?

Species should not change after creation.
Energy changes through eating, living and division.
Generation changes when a new microbe is created.
This protects the object's data.

### Why does tick() save the count before the loop?

The before variable stores the original number of microbes.
New microbes should not be processed in the same tick.
They start living in the next tick.

### What bug did I encounter and how did I fix it?

I had a problem with different Java versions.
The code was compiled with Java 21, but Java 8 could not run it.
I changed the Java path in the terminal.
After that, the program worked correctly.

## 5. AI Use

I used ChatGPT for Java coding assistance, class explanations,
debugging and preparing this README.

ChatGPT helped me understand Microbe, PetriDish, Main
and PetriTests.

I ran the program, checked the test results
and captured the screenshots.