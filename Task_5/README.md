# Report Card Generator

## About the Project

This is a Java-based report card generation program that reads students' marks from a text file and prepares their academic results.

The program calculates each student's total marks, percentage, grade and pass or fail status. It also identifies the class topper, calculates the class average, displays skipped records and saves the generated report in a separate text file.

## Features

- Reads student details and marks from an external text file.
- Processes marks for five subjects: Maths, Physics, Chemistry, English and Computer.
- Calculates the total marks and percentage of each student.
- Assigns grades based on the student's percentage.
- Checks the pass or fail status using a minimum passing mark of 40 in each subject.
- Identifies and displays the class topper.
- Calculates the overall class average.
- Displays the total number of passed and failed students.
- Validates student records and checks whether marks are between 0 and 100.
- Skips invalid records and displays the reason for skipping them.
- Allows the user to search for an individual student's result by name.
- Displays the generated report on the screen.
- Saves the complete report in a `report.txt` file.
- Handles file-related errors and invalid marks.

## Concepts Used

- Java File Handling
- File and PrintWriter classes
- Scanner for reading user input and files
- ArrayList for storing student results and errors
- Arrays for storing subject names
- String methods and string formatting
- For and while loops
- If-else conditional statements
- Exception handling using try-catch
- NumberFormatException and FileNotFoundException
- User-defined methods
- Static variables and constants
- Input validation using regular expressions

## How to Run

1. Open the project in IntelliJ IDEA.
2. Open the `Task_5` package.
3. Keep the `students.txt` file ready with student names and marks.
4. Enter the student records in the following format:

   `Name,Maths,Physics,Chemistry,English,Computer`

5. Run the `ReportCard` Java file.
6. Enter `students.txt` when asked for the marks file name.
7. View the generated report and search for individual student results.
8. Check the `report.txt` file for the saved report.

## Language and Tool

- Java
- IntelliJ IDEA