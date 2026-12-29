
package Task_3;

import java.util.ArrayList;
import java.util.Scanner;

abstract class Member {

    private String memberName;
    private int id;

    public Member(String memberName, int id) {
        this.memberName = memberName;
        this.id = id;
    }

    public String getName() {
        return memberName;
    }
    public int getMemberId() {
        return id;
    }
    public abstract String getRole();
    public abstract void performRole();

    public void showDetails() {
        System.out.println("\nMember ID: " + id);
        System.out.println("Member Name: " + memberName);
        System.out.println("Assigned Role: " + getRole());

        performRole();
    }
}

class President extends Member {

    public President(String memberName, int id) {
        super(memberName, id);
    }

    @Override
    public String getRole() {
        return "President";
    }

    @Override
    public void performRole() {
        System.out.println("Duties: Handles club leadership and supervises activities.");
    }
}

class Treasurer extends Member {

    private double totalBudget;
    private double totalExpenses;

    public Treasurer(String memberName, int id, double totalBudget, double totalExpenses) {
        super(memberName, id);
        this.totalBudget = totalBudget;
        this.totalExpenses = totalExpenses;
    }

    @Override
    public String getRole() {
        return "Treasurer";
    }

    @Override
    public void performRole() {

        System.out.println("Duties: Takes care of the club's financial records.");
        System.out.println("Available Budget: Rs. " + totalBudget);
        System.out.println("Expenses Made: Rs. " + totalExpenses);
        System.out.println("Balance Amount: Rs. " + (totalBudget - totalExpenses));
    }
}

class Volunteer extends Member {

    public Volunteer(String memberName, int id) {
        super(memberName, id);
    }

    @Override
    public String getRole() {
        return "Volunteer";
    }

    @Override
    public void performRole() {
        System.out.println("Duties: Assists in arranging and managing club events.");
    }
}

public class CampusClubManager {

    public static String getValidName(Scanner input, String message) {
        String name;

        while (true) {

            System.out.print(message);
            name = input.nextLine().trim();

            if (name.isEmpty()) {
                System.out.println("Name cannot be empty. Please try again.");
            }
            else if (!name.matches("[a-zA-Z]+([ '-][a-zA-Z]+)*")) {
                System.out.println("Invalid name! Use alphabets, spaces, hyphens or apostrophes only.");
            }
            else {
                return name;
            }
        }
    }

    public static double getValidAmount(Scanner input) {
        while (true) {

            if (input.hasNextDouble()) {
                double value = input.nextDouble();
                input.nextLine();

                if (Double.isFinite(value) && value >= 0) {
                    return value;
                }

                System.out.print("Invalid amount! Enter a non-negative value: ");

            } else {
                System.out.print("Wrong input! Please enter a numeric value: ");
                input.nextLine();
            }
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Member> clubMembers = new ArrayList<>();
        String clubName = getValidName(input, "Enter Club Name: ");

        System.out.println("\n==================================");
        System.out.println("         " + clubName.toUpperCase());
        System.out.println("    CLUB MANAGEMENT SYSTEM");
        System.out.println("==================================");

        System.out.print("\nHow many members do you want to register? ");

        while (true) {

            while (!input.hasNextInt()) {
                System.out.print("Invalid entry! Enter a whole number: ");
                input.nextLine();
            }

            int totalMembers = input.nextInt();
            input.nextLine();

            if (totalMembers > 0) {
                boolean presidentExists = false;

                for (int count = 0; count < totalMembers; count++) {

                    System.out.println("\nMember Registration " + (count + 1));
                    String name = getValidName(input, "Enter member name: ");
                    int memberCode = 101 + count;

                    System.out.println("\nChoose the member's position:");
                    System.out.println("1. President");
                    System.out.println("2. Treasurer");
                    System.out.println("3. Volunteer");

                    System.out.print("Select an option: ");

                    while (!input.hasNextInt()) {
                        System.out.print("Invalid option! Choose between 1, 2 and 3: ");
                        input.nextLine();
                    }

                    int roleChoice = input.nextInt();
                    input.nextLine();

                    switch (roleChoice) {

                        case 1:

                            if (presidentExists) {
                                System.out.println("A President is already registered!");
                                System.out.println("Please select another role.");
                                count--;
                            } else {
                                clubMembers.add(new President(name, memberCode));
                                presidentExists = true;
                                System.out.println("President registration completed!");
                            }

                            break;

                        case 2:

                            System.out.print("Enter the club's total budget: Rs. ");
                            double budget = getValidAmount(input);

                            System.out.print("Enter the total amount spent: Rs. ");
                            double expenses = getValidAmount(input);

                            clubMembers.add(new Treasurer(name, memberCode, budget, expenses));
                            System.out.println("Treasurer registration completed!");
                            break;

                        case 3:

                            clubMembers.add(new Volunteer(name, memberCode));
                            System.out.println("Volunteer registration completed!");
                            break;

                        default:

                            System.out.println("Invalid selection! Please enter member details again.");
                            count--;
                    }
                }

                break;

            } else {

                System.out.print("Please enter at least one member: ");
            }
        }

        System.out.println("\n==================================");
        System.out.println("          " + clubName.toUpperCase());
        System.out.println("          REGISTERED MEMBERS");
        System.out.println("==================================");

        for (Member person : clubMembers) {
            person.showDetails();
            System.out.println("----------------------------------");
        }

        System.out.println("\nClub Name: " + clubName);
        System.out.println("Number of members registered: " + clubMembers.size());
        System.out.println("Club registration process has been completed!");

        input.close();
    }
}
