# Report Card Generator

## About the Project

Report Card Generator is a Java-based console application that processes student details and marks from a text file and creates a complete result report.

The program supports multiple subjects for each student and calculates their total marks, percentage and grade. It also determines whether a student has passed or failed and saves the generated results along with a class performance summary in a separate text file.

## Features

- Reads student records from the `students.txt` file.
- Supports multiple subjects and marks for each student.
- Calculates the total marks and percentage for every student.
- Assigns grades based on the calculated percentage.
- Determines the pass or fail status using a minimum passing percentage of 35%.
- Validates student names, subject names and marks.
- Rejects records containing invalid data or duplicate subjects.
- Skips empty lines and incorrect student records.
- Displays student results on the console.
- Saves individual student reports in the `report.txt` file.
- Generates a class performance summary showing total records, valid records, rejected records, passed students and failed students.
- Handles file errors when the input file is missing or the report cannot be created.

## Concepts Used

- File handling using File class
- Scanner for reading file data
- PrintWriter for writing the report
- ArrayList for storing subjects and marks
- Methods for grade calculation
- Loops and conditional statements
- Exception handling
- String methods and regular expressions
- NumberFormatException handling
- Try-with-resources for automatic file closing

## How to Run

1. Open the project in IntelliJ IDEA.
2. Keep the `students.txt` file in the project root folder.
3. Open the `Task_5` package.
4. Run the `ReportCardGenerator` Java file.
5. The program will read and process the student records automatically.
6. Check the console for student results and the class performance summary.
7. Open the generated `report.txt` file to view the complete report.

## Language and Tool

- Java
- IntelliJ IDEA