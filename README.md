# Petri Lab: Grow Your First Colony

## 1. Project Description

This project simulates the life of microbes in a Petri dish using Java and Object-Oriented Programming (OOP).

The program has two main classes: `Microbe` and `PetriDish`. Microbes can eat food, lose energy, grow, divide into new microbes, and die. The PetriDish class stores microbes in an array and controls their life cycle using ticks.

The project also includes tests to check different situations and make sure the program works correctly.

## 2. How to Compile and Run

**Requirements:** Java 17 or newer.

Open the terminal in the project folder and use these commands:

```bash
javac -d out src/*.java
java -cp out Main
```

To run the tests:

```bash
java -cp out PetriTests
```

## 3. Screenshots

### Main Program Output

The program demonstrates:
- Initial state of the Petri dish.
- Microbe division.
- Microbe death.
- Removal of dead microbes.
- Final results and average energy.

![Main Output](docs/screenshots/main.png)

### PetriTests Output

All 14 tests passed successfully, with 0 failed tests.

![Test Results](docs/screenshots/tests.png)

## 4. Questions and Answers

**1. Why are there no setters for species, energy and generation?**

There are no setters because these fields should be protected from incorrect changes. Species and generation are important characteristics of a microbe. Energy must change only through methods such as eat(), live() and divide(). This helps keep the program logic correct.

**2. Why does tick() save the count before division?**

The variable `before` saves the original number of microbes before division. This ensures that new daughters do not live or divide during the same tick. They start participating in the next tick.

**3. What bug did you meet and how did you fix it?**

I had a problem with the tick() method. New daughter microbes were being processed during the same tick when they were created. I fixed this by saving the original number of microbes in a variable called `before` before the division process. This ensures that new microbes start their life cycle from the next tick.

## 5. AI Use

ChatGPT was used to understand the assignment requirements, explain Java and OOP concepts, and help review the program structure and test results. The code was tested in IntelliJ IDEA. AI assistance was used during the development process.