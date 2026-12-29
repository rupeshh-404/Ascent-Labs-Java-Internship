
package Task_5;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class ReportCardGenerator {

    public static String getGrade(double percentage) {

        if (percentage >= 90) {
            return "A+";
        } else if (percentage >= 80) {
            return "A";
        } else if (percentage >= 70) {
            return "B";
        } else if (percentage >= 60) {
            return "C";
        } else if (percentage >= 35) {
            return "D";
        } else {
            return "F";
        }
    }

    public static void main(String[] args) {

        File studentFile = new File("students.txt");

        if (!studentFile.exists()) {
            System.out.println("Unable to find students.txt!");
            System.out.println("Make sure the file is present in the project folder.");
            return;
        }

        int totalRecords = 0;
        int studentCount = 0;
        int rejectedRecords = 0;
        int passedStudents = 0;
        int failedStudents = 0;

        try (Scanner reader = new Scanner(studentFile);
             PrintWriter report = new PrintWriter("report.txt")) {

            report.println("==========================================");
            report.println("           STUDENT RESULT REPORT");
            report.println("==========================================");

            System.out.println("Processing student information...\n");

            while (reader.hasNextLine()) {
                String record = reader.nextLine().trim();

                if (record.isEmpty()) {
                    continue;
                }

                totalRecords++;
                String[] details = record.split(",", -1);

                if (details.length < 3 || (details.length - 1) % 2 != 0) {
                    System.out.println("Skipping incorrect record: " + record);
                    rejectedRecords++;
                    continue;
                }
                String name = details[0].trim();

                if (name.isEmpty() || !name.matches("[a-zA-Z]+([ '-][a-zA-Z]+)*")) {
                    System.out.println("Invalid student name: " + name);
                    rejectedRecords++;
                    continue;
                }

                ArrayList<String> subjectList = new ArrayList<>();
                ArrayList<Integer> markList = new ArrayList<>();
                int marksTotal = 0;
                boolean isValid = true;

                for (int i = 1; i < details.length; i += 2) {
                    String subjectName = details[i].trim();
                    String markValue = details[i + 1].trim();

                    if (subjectName.isEmpty()) {
                        isValid = false;
                        break;
                    }
                    boolean duplicateSubject = false;

                    for (String subject : subjectList) {
                        if (subject.equalsIgnoreCase(subjectName)) {
                            duplicateSubject = true;
                            break;
                        }
                    }

                    if (duplicateSubject) {
                        isValid = false;
                        break;
                    }

                    try {
                        int mark = Integer.parseInt(markValue);
                        if (mark < 0 || mark > 100) {
                            isValid = false;
                            break;
                        }
                        subjectList.add(subjectName);
                        markList.add(mark);
                        marksTotal += mark;

                    } catch (NumberFormatException e) {
                        isValid = false;
                        break;
                    }
                }

                if (!isValid || subjectList.isEmpty()) {
                    System.out.println("Invalid subject or marks found: " + record);
                    rejectedRecords++;
                    continue;
                }

                double percentage = (double) marksTotal / markList.size();
                String grade = getGrade(percentage);
                String result;

                if (percentage >= 35) {
                    result = "PASS";
                    passedStudents++;
                } else {
                    result = "FAIL";
                    failedStudents++;
                }

                System.out.println("\nStudent Name: " + name);
                report.println("\nStudent Name: " + name);

                for (int i = 0; i < subjectList.size(); i++) {
                    System.out.println(subjectList.get(i) + ": " + markList.get(i) + "/100");
                    report.println(subjectList.get(i) + ": " + markList.get(i) + "/100");
                }

                System.out.printf("Total Score: %d/%d%n", marksTotal, markList.size() * 100);
                System.out.printf("Percentage: %.2f%%%n", percentage);
                System.out.println("Grade: " + grade);
                System.out.println("Result: " + result);
                System.out.println("------------------------------------------");

                report.println("Total Score: " + marksTotal + "/" + (markList.size() * 100));
                report.printf("Percentage: %.2f%%%n", percentage);
                report.println("Grade: " + grade);
                report.println("Result: " + result);
                report.println("------------------------------------------");

                studentCount++;
            }

            report.println("\n==========================================");
            report.println("         CLASS PERFORMANCE SUMMARY");
            report.println("==========================================");
            report.println("Total records processed: " + totalRecords);
            report.println("Valid student records: " + studentCount);
            report.println("Invalid records: " + rejectedRecords);
            report.println("Students passed: " + passedStudents);
            report.println("Students failed: " + failedStudents);
            report.println("Passing percentage: 35%");
            report.println("==========================================");

            System.out.println("\n==========================================");
            System.out.println("         CLASS PERFORMANCE SUMMARY");
            System.out.println("==========================================");
            System.out.println("Total records processed: " + totalRecords);
            System.out.println("Valid student records: " + studentCount);
            System.out.println("Invalid records: " + rejectedRecords);
            System.out.println("Students passed: " + passedStudents);
            System.out.println("Students failed: " + failedStudents);
            System.out.println("Passing percentage: 35%");
            System.out.println("==========================================");

            System.out.println("\nStudent report generated successfully!");
            System.out.println("Check report.txt for the complete report.");

        } catch (FileNotFoundException e) {
            System.out.println("File error! Unable to read or create the report.");
        }
    }
}
