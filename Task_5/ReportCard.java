package Task_5;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class ReportCard {
    // Each subject is out of 100
    static final String[] SUBJECTS = {"Maths", "Physics", "Chemistry", "English", "Computer"};
    static final int PASS_MARK = 40;

    static ArrayList<String> results = new ArrayList<>();  // good rows
    static ArrayList<String> problems = new ArrayList<>(); // skipped rows
    static String topper = "";
    static double topScore = -1;
    static double sumOfPercentages = 0;  // for the class average
    static int passed = 0;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        readMarks(input);

        if (results.isEmpty()) {
            System.out.println("No valid student records found.");
        }
        writeReport("report.txt");
        searchStudent(input);
        input.close();
    }

    // Ask for the file name until a file can be opened
    static void readMarks(Scanner input) {
        while (true) {
            System.out.print("Enter marks file name (example: students.txt): ");
            String fileName = input.nextLine().trim();

            try (Scanner file = new Scanner(new File(fileName))) {
                int lineNumber = 0;
                while (file.hasNextLine()) {
                    String line = file.nextLine().trim();
                    lineNumber++;
                    // skip blank lines and the heading line that starts with #
                    if (!line.isEmpty() && !line.startsWith("#")) {
                        processLine(line, lineNumber);
                    }
                }
                return;
            } catch (FileNotFoundException e) {
                System.out.println("Error: file not found. Please try again.");
            }
        }
    }

    // One line looks like: Name,Maths,Physics,Chemistry,English,Computer
    static void processLine(String line, int lineNumber) {
        String[] parts = line.split(",", -1);
        String name = parts[0].trim();

        if (name.isEmpty() || parts.length != SUBJECTS.length + 1) {
            problems.add("Record " + lineNumber + ": need a name and " + SUBJECTS.length + " marks");
            return;
        }

        double total = 0;
        boolean isPass = true;
        String row = String.format("%-15s", name);
        try {
            for (int i = 1; i <= SUBJECTS.length; i++) {
                double mark = Double.parseDouble(parts[i].trim());
                if (!(mark >= 0 && mark <= 100)) {
                    problems.add("Record " + lineNumber + " (" + name + "): marks must be 0 to 100");
                    return;
                }
                total += mark;
                row += String.format("%10s", formatMark(mark));
                if (mark < PASS_MARK) {
                    isPass = false;  // failed in this subject
                }
            }
        } catch (NumberFormatException e) {
            problems.add("Record " + lineNumber + " (" + name + "): a mark is not a number");
            return;
        }

        double percentage = total / SUBJECTS.length;
        String grade = isPass ? getGrade(percentage) : "F";
        row += String.format("%7s%8.2f%%  %-5s %s", formatMark(total), percentage,
                grade, isPass ? "PASS" : "FAIL");
        results.add(row);

        sumOfPercentages += percentage;
        if (isPass) {
            passed++;
        }

        if (percentage > topScore) {
            topScore = percentage;
            topper = name;
        }
    }

    // Shows 88.0 as 88, but keeps 72.5 as it is
    static String formatMark(double mark) {
        if (mark == (int) mark) {
            return String.valueOf((int) mark);
        }
        return String.valueOf(mark);
    }

    // The column titles, including subject names
    static String getHeading() {
        String heading = String.format("%-15s", "Name");
        for (String subject : SUBJECTS) {
            heading += String.format("%10s", subject);
        }
        return heading + "  Total  Percent  Grade Result";
    }

    static String getGrade(double percentage) {
        if (percentage >= 90) return "A+";
        if (percentage >= 80) return "A";
        if (percentage >= 70) return "B";
        if (percentage >= 60) return "C";
        if (percentage >= 40) return "D";
        return "F";
    }

    // Build the report once, so screen and file always match
    static String buildReport() {
        String report = "========== REPORT CARD ==========\n";
        report += "Each subject is out of 100. Pass mark: " + PASS_MARK + "\n";
        report += getHeading() + "\n";
        for (String row : results) {
            report += row + "\n";
        }
        if (!results.isEmpty()) {
            report += String.format("%nClass topper: %s (%.2f%%)%n", topper, topScore);
            report += String.format("Class average: %.2f%%%n", sumOfPercentages / results.size());
            report += "Passed: " + passed + ", Failed: " + (results.size() - passed) + "\n";
        }
        if (!problems.isEmpty()) {
            report += "\nSkipped records:\n";
            for (String problem : problems) {
                report += "- " + problem + "\n";
            }
        }
        return report;
    }

    static void writeReport(String fileName) {
        String report = buildReport();
        System.out.println("\n" + report);  // show it on the screen

        try (PrintWriter out = new PrintWriter(fileName)) {
            out.print(report);               // save the same text to the file
            // PrintWriter hides write errors, so check for them
            if (out.checkError()) {
                System.out.println("Error: the report could not be saved completely.");
            } else {
                System.out.println("Report saved to " + fileName);
            }
        } catch (IOException e) {
            System.out.println("Error: could not create the report file.");
        }
    }

    // Look up one student's result
    static void searchStudent(Scanner input) {
        while (!results.isEmpty()) {
            System.out.print("\nSearch a student by name (or type exit): ");
            String name = input.nextLine().trim();
            if (name.equalsIgnoreCase("exit")) {
                return;
            }

            boolean found = false;
            for (String row : results) {
                // the name is in the first 15 characters or more
                if (row.toLowerCase().startsWith(name.toLowerCase() + " ") && !name.isEmpty()) {
                    System.out.println(getHeading());
                    System.out.println(row);
                    found = true;
                }
            }
            if (!found) {
                System.out.println("No student found with that name.");
            }
        }
    }
}