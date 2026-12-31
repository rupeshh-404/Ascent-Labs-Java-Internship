package Task_3;

import java.util.ArrayList;
import java.util.Scanner;

// Base class: what every member has in common
abstract class Member {
    private String name;  // private = encapsulation

    Member(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }

    // Each role must write its own version of these
    abstract String getRole();
    abstract String getPermission();
    abstract String getRecord();
    abstract void performDuty(Scanner input);
}

class President extends Member {
    private int events = 0;

    President(String name) {
        super(name);
    }

    String getRole()       { return "President"; }
    String getPermission() { return "Approve events"; }
    String getRecord()     { return events + " event(s) approved"; }

    void performDuty(Scanner input) {
        String event = CampusClubManager.readText(input, "Event to approve: ");
        events++;
        System.out.println(getName() + " approved the event: " + event);
    }
}

class Treasurer extends Member {
    private int funds = 0;

    Treasurer(String name) {
        super(name);
    }

    String getRole()       { return "Treasurer"; }
    String getPermission() { return "Handle money"; }
    String getRecord()     { return "Rs. " + funds + " collected"; }

    void performDuty(Scanner input) {
        int amount = CampusClubManager.readNumber(input, "Amount collected (1-10000): ", 1, 10000);
        funds += amount;
        System.out.println(getName() + " added Rs. " + amount + " to the club funds.");
    }
}

class Volunteer extends Member {
    private int hours = 0;

    Volunteer(String name) {
        super(name);
    }

    String getRole()       { return "Volunteer"; }
    String getPermission() { return "Help at events"; }
    String getRecord()     { return hours + " hour(s) worked"; }

    void performDuty(Scanner input) {
        int worked = CampusClubManager.readNumber(input, "Hours worked (1-12): ", 1, 12);
        hours += worked;
        System.out.println(getName() + " logged " + worked + " hour(s).");
    }
}

public class CampusClubManager {
    static ArrayList<Member> members = new ArrayList<>();

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice = 0;

        while (choice != 4) {
            System.out.println("\n=== CAMPUS CLUB MANAGER ===");
            System.out.println("1. Add member");
            System.out.println("2. Perform a member's duty");
            System.out.println("3. Show club summary");
            System.out.println("4. Exit");
            choice = readNumber(input, "Choose (1-4): ", 1, 4);

            if (choice == 1) {
                addMember(input);
            } else if (choice == 2) {
                doDuty(input);
            } else if (choice == 3) {
                showSummary();
            }
        }
        System.out.println("Goodbye!");
        input.close();
    }

    static void addMember(Scanner input) {
        String name = readText(input, "Name: ");
        if (!name.matches("[a-zA-Z ]+")) {
            System.out.println("Error: a name can have only letters and spaces.");
            return;
        }
        if (findMember(name) != null) {
            System.out.println("Error: this member already exists.");
            return;
        }

        System.out.println("1. President  2. Treasurer  3. Volunteer");
        int role = readNumber(input, "Role (1-3): ", 1, 3);

        if (role == 1 && hasRole("President")) {
            System.out.println("Error: the club already has a President.");
        } else if (role == 2 && hasRole("Treasurer")) {
            System.out.println("Error: the club already has a Treasurer.");
        } else {
            if (role == 1) {
                members.add(new President(name));
            } else if (role == 2) {
                members.add(new Treasurer(name));
            } else {
                members.add(new Volunteer(name));
            }
            System.out.println(name + " added successfully.");
        }
    }

    static void doDuty(Scanner input) {
        Member member = findMember(readText(input, "Member name: "));
        if (member == null) {
            System.out.println("Error: member not found.");
        } else {
            member.performDuty(input);  // polymorphism: runs that role's version
        }
    }

    static void showSummary() {
        if (members.isEmpty()) {
            System.out.println("No members yet.");
            return;
        }
        System.out.printf("%n%-20s %-11s %-16s %s%n", "NAME", "ROLE", "PERMISSION", "RECORD");
        for (Member m : members) {
            System.out.printf("%-20s %-11s %-16s %s%n",
                    m.getName(), m.getRole(), m.getPermission(), m.getRecord());
        }
        System.out.println("Total members: " + members.size());
    }

    static Member findMember(String name) {
        for (Member m : members) {
            if (m.getName().equalsIgnoreCase(name)) {
                return m;
            }
        }
        return null;
    }

    static boolean hasRole(String role) {
        for (Member m : members) {
            if (m.getRole().equals(role)) {
                return true;
            }
        }
        return false;
    }

    // Ask until the text is not empty
    static String readText(Scanner input, String message) {
        while (true) {
            System.out.print(message);
            String text = input.nextLine().trim();
            if (!text.isEmpty()) {
                return text;
            }
            System.out.println("Error: this cannot be empty.");
        }
    }

    // Ask until a whole number within the range is typed
    static int readNumber(Scanner input, String message, int min, int max) {
        while (true) {
            String text = readText(input, message);
            if (text.matches("\\d{1,5}")) {
                int number = Integer.parseInt(text);
                if (number >= min && number <= max) {
                    return number;
                }
            }
            System.out.println("Error: enter a number from " + min + " to " + max + ".");
        }
    }
}