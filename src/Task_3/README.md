# Campus Club Manager

## About the Project

Campus Club Manager is a Java-based console application designed to manage members of a college club. It allows users to register members under different roles, such as President, Treasurer and Volunteer.

The program collects member details, assigns unique member IDs and displays their responsibilities. It also provides the Treasurer with an option to enter the club budget and expenses to calculate the remaining balance.

## Features

- Accepts the club name and member details through user input.
- Supports three member roles: President, Treasurer and Volunteer.
- Assigns a unique ID to each registered member.
- Prevents registration of more than one President.
- Displays member names, IDs, assigned roles and responsibilities.
- Allows the Treasurer to enter the total budget and expenses.
- Calculates and displays the remaining budget balance.
- Validates member names to accept only alphabets, spaces, hyphens and apostrophes.
- Checks budget and expense values to prevent negative or invalid amounts.
- Stores all registered members in a single ArrayList.
- Displays the complete list of registered members after registration.

## Concepts Used

- Classes and objects
- Abstraction and inheritance
- Method overriding
- Encapsulation
- ArrayList for storing members
- Constructors and super keyword
- Abstract methods
- Scanner for user input
- Switch statements and loops
- Input validation using regular expressions

## How to Run

1. Open the project in IntelliJ IDEA.
2. Open the `Task_3` package.
3. Run the `CampusClubManager` Java file.
4. Enter the club name and the total number of members to register.
5. Enter each member's name and select their role.
6. If the selected role is Treasurer, enter the club budget and total expenses.
7. After registration, the program displays all member details and their responsibilities.

## Language and Tool

- Java
- IntelliJ IDEA