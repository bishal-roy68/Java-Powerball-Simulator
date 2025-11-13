# PowerBall Simulator

This project is a simple Powerball lottery simulator built in Java. I originally created it for my CIS 296 Java Programming class, and I’m sharing it here as part of my personal portfolio. The program generates a Powerball drawing, compares it with the user’s ticket, and shows the results based on how many numbers matched.

### What the program does:
- The program lets you pick your own numbers and checks if they are valid or not.
- The program lets you buy random tickets.
- The program keeps running in a loop so you can play multiple rounds.
- At the end the program shows how much you spent, won, and lost!
- The program includes JUnit tests for the main methods.

### How the Simulator Works:
- Generates 5 white balls (numbers 1–69)
- Generates 1 Powerball (number 1–26)
- Uses a Ticket object to store the player’s numbers
- Compares the player’s ticket with the random drawing
- Outputs the total matches and prize category
- Uses Java OOP concepts (classes, methods, and encapsulation)

### Features:
- Random Powerball number generator
- Player ticket creation (fixed or auto-generated)
- Matching logic for all Powerball rules
- Clean program output
- Optional JUnit test for the game logic
- Simple object-oriented design

### How to Run the Program:
- Open a terminal inside the src/ folder
- Compile all files: "javac *.java */*/*.java"
- Run the main program: "java Main"

### Notes:

This project helped me practice Java fundamentals like loops, arrays, random number generation, and basic testing. It also gave me good experience organizing Java files into packages and writing cleaner, modular code.

---

## Screenshots:

### Successful screenshot of the program running:
![Simulator](screenshot-simulator.png)

### Successful screenshot of the passing unit tests:
![Unit Tests](screenshot-tests.png)

---
