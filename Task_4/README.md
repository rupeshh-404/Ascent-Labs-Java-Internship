# Mess Bill Splitter

## About the Project

This is a Java-based expense management program designed to help roommates or a group of people split their shared expenses equally.

The program records who paid for each expense, calculates everyone's share and maintains individual balances. It also displays who owes money to whom, making it easier to settle shared bills.

## Features

- Allows users to add 2 to 20 people who share the expenses.
- Validates names and prevents duplicate entries.
- Allows users to record expenses by entering the payer, amount and expense description.
- Accepts positive amounts in rupees, including decimal values up to two decimal places.
- Splits every expense equally among all participants.
- Handles leftover paise during expense splitting.
- Maintains individual balances for every participant.
- Displays all recorded expenses with the payer's name and expense description.
- Calculates and displays the total amount spent.
- Shows who owes money and who should receive money.
- Displays a message when all expenses are settled.
- Validates user input to prevent invalid names, amounts and menu choices.

## Concepts Used

- Object-Oriented Programming (OOP)
- Classes and constructors
- ArrayList for storing names and expenses
- HashMap for maintaining individual balances
- Scanner for user input
- While and for loops
- Nested for loops
- If-else conditional statements
- String methods and regular expressions
- Mathematical calculations using Math.min() and Math.round()
- Data handling using paise to avoid decimal calculation errors
- User-defined methods
- Input validation

## How to Run

1. Open the project in IntelliJ IDEA.
2. Open the `Task_4` package.
3. Run the `MessBillSplitter` Java file.
4. Enter the number of people sharing the expenses.
5. Enter the names of all participants.
6. Select an option from the menu to add expenses, view expenses or check who owes whom.
7. Select Exit to close the program.

## Language and Tool

- Java
- IntelliJ IDEA