# Number Guessing Game

## About the Project

This is a simple Java-based guessing game. The program generates a random number between 1 and 100, and the player has to guess that number.

After each guess, the program provides a hint telling the player whether the guessed number is too high or too low. It also tells the player when the guess is very close to the correct number. After finding the correct number, the program displays the total attempts and awards a rank based on the player's performance.

## Features

- Generates a random number between 1 and 100 for each game.
- Provides high and low hints after each guess.
- Displays an additional hint when the guess is within 5 numbers of the correct answer.
- Checks user input to avoid invalid entries.
- Ensures that guesses are within the range of 1 to 100.
- Displays the total number of attempts taken.
- Awards different ranks based on the number of attempts.
- Displays a thank-you message when the game ends.

## Concepts Used

- Java Random class
- Scanner for user input
- While loop
- If-else conditional statements
- Ternary operator
- Input validation using hasNextInt()
- Math.abs() method
- Break and continue statements

## How to Run

1. Open the project in IntelliJ IDEA.
2. Open the `Task_1` package.
3. Run the `NumberGuessingGame` Java file.
4. Enter a number between 1 and 100 and follow the hints.
5. Continue guessing until you find the correct number.
6. Check your attempts and rank after completing the game.

## Language and Tool

- Java
- IntelliJ IDEA