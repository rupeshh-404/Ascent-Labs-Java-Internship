# Mess Bill Splitter

## About the Project

Mess Bill Splitter is a Java-based console application that helps a group of members manage and divide their shared expenses equally.

The program collects member details and records expenses by taking the name of the person who paid, the amount spent and the purpose of the expense. It calculates the total expenses, individual shares and each member's balance. It also generates a final settlement showing who needs to pay and who should receive money.

## Features

- Registers multiple members through user input.
- Prevents empty and duplicate member names.
- Records expenses along with the payer's name, amount and description.
- Checks whether the person making a payment is a registered member.
- Calculates the total expenses and the equal share for each member.
- Displays the total amount paid by every member.
- Calculates individual balances to identify who needs to pay or receive money.
- Generates a final settlement showing payments between members.
- Uses paise instead of decimal rupee values for accurate money calculations.
- Validates member counts and expense amounts to avoid invalid entries.
- Displays a complete expense report with all recorded transactions.

## Concepts Used

- Classes and objects
- ArrayList for storing members and expenses
- HashMap for maintaining member balances
- Methods for input validation and calculations
- Loops and conditional statements
- Scanner for user input
- Math class for settlement calculations
- String methods and regular expressions
- Constructor for initializing expense details

## How to Run

1. Open the project in IntelliJ IDEA.
2. Open the `Task_4` package.
3. Run the `MessBillSplitter` Java file.
4. Enter the total number of members and their names.
5. Enter the number of expenses along with the payer's name, amount and expense description.
6. View the complete expense report and total amount paid by each member.
7. Check the individual balances and final settlement to see who needs to pay or receive money.

## Language and Tool

- Java
- IntelliJ IDEA