# Reflection

While developing Report Card Generator, I learned how to work with file handling in Java to read student information from one text file and generate results in another file.

Initially, the program needed a better way to handle multiple subjects and different student records. I improved it by using ArrayLists to store subject names and marks for each student. I also added validation to identify incorrect records, invalid marks, empty subject names and duplicate subjects.

Another improvement was implementing automatic grade calculation and pass or fail status based on the student's percentage. I also added a class performance summary to display the total number of records, valid and rejected entries, and the number of students who passed or failed.

To make the program more reliable, I used exception handling for incorrect mark values and file-related errors. The generated report is saved in `report.txt`, making it easier to view and maintain the results.

Through this task, I gained more practice with Java file handling, collections, exception handling and data validation. It also helped me understand how Java can be used to process stored information and generate organized reports automatically.