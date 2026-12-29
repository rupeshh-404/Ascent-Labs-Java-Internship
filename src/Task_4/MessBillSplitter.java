
package Task_4;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

class Expense {

    String paidBy;
    long amountPaise;
    String purpose;

    public Expense(String paidBy, long amountPaise, String purpose) {
        this.paidBy = paidBy;
        this.amountPaise = amountPaise;
        this.purpose = purpose;
    }
}

public class MessBillSplitter {

    public static int getPositiveNumber(Scanner input, String message) {
        int value;

        while (true) {
            System.out.print(message);

            if (input.hasNextInt()) {
                value = input.nextInt();
                input.nextLine();

                if (value > 0) {
                    return value;
                }

            } else {
                input.nextLine();
            }

            System.out.println("Invalid input! Enter a number greater than zero.");
        }
    }

    public static String getValidName(Scanner input, ArrayList<String> memberList) {
        String name;

        while (true) {

            System.out.print("Enter member name: ");
            name = input.nextLine().trim();

            if (name.isEmpty()) {
                System.out.println("Name cannot be empty. Try again.");
                continue;
            }

            if (!name.matches("[a-zA-Z]+([ '-][a-zA-Z]+)*")) {
                System.out.println("Invalid name! Use alphabets, spaces, hyphens or apostrophes only.");
                continue;
            }

            boolean duplicate = false;

            for (String member : memberList) {

                if (member.equalsIgnoreCase(name)) {
                    duplicate = true;
                    break;
                }
            }

            if (duplicate) {
                System.out.println("This member is already registered. Enter another name.");
            } else {
                return name;
            }
        }
    }

    public static long getAmount(Scanner input) {

        while (true) {
            System.out.print("Enter expense amount in Rs.: ");

            if (input.hasNextDouble()) {

                double amount = input.nextDouble();
                input.nextLine();

                if (Double.isFinite(amount) && amount > 0
                        && amount <= Long.MAX_VALUE / 100.0) {
                    return Math.round(amount * 100);
                }

            } else {
                input.nextLine();
            }

            System.out.println("Invalid amount! Please enter a valid amount greater than zero.");
        }
    }

    public static String displayMoney(long amountPaise) {
        return String.format("Rs. %.2f", amountPaise / 100.0);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<String> memberList = new ArrayList<>();
        ArrayList<Expense> expenseList = new ArrayList<>();
        HashMap<String, Long> memberBalances = new HashMap<>();

        System.out.println("==================================");
        System.out.println("       MESS EXPENSE MANAGER");
        System.out.println("==================================");

        int totalMembers = getPositiveNumber(input, "\nEnter total number of members: ");

        for (int i = 0; i < totalMembers; i++) {

            System.out.println("\nMember " + (i + 1));
            String memberName = getValidName(input, memberList);
            memberList.add(memberName);
            memberBalances.put(memberName, 0L);
        }

        System.out.println("\n---------- EXPENSE DETAILS ----------");

        int expenseCount = getPositiveNumber(input, "Enter the number of expenses: ");

        for (int i = 0; i < expenseCount; i++) {

            System.out.println("\nExpense Entry " + (i + 1));
            System.out.println("Registered Members: " + memberList);
            System.out.print("Enter the name of the person who paid: ");
            String paidBy = input.nextLine().trim();

            while (true) {
                String registeredName = null;

                for (String member : memberList) {
                    if (member.equalsIgnoreCase(paidBy)) {
                        registeredName = member;
                        break;
                    }
                }

                if (registeredName != null) {
                    paidBy = registeredName;
                    break;
                }

                System.out.print("Member not found! Enter a registered name: ");
                paidBy = input.nextLine().trim();
            }

            long amount = getAmount(input);
            System.out.print("Enter expense description: ");
            String purpose = input.nextLine().trim();

            while (purpose.isEmpty()) {
                System.out.print("Description cannot be empty. Enter again: ");
                purpose = input.nextLine().trim();
            }

            Expense newExpense = new Expense(paidBy, amount, purpose);
            expenseList.add(newExpense);
            System.out.println("Expense added successfully!");
        }

        System.out.println("\n========== EXPENSE REPORT ==========");
        long totalAmount = 0;

        for (Expense item : expenseList) {

            System.out.println(item.paidBy + " paid " + displayMoney(item.amountPaise) + " for " + item.purpose);
            totalAmount += item.amountPaise;
            long oldAmount = memberBalances.get(item.paidBy);
            memberBalances.put(item.paidBy, oldAmount + item.amountPaise);
        }

        System.out.println("-------------------------------------");
        System.out.println("Overall Expense: " + displayMoney(totalAmount));
        System.out.println("\n========== TOTAL AMOUNT PAID ==========");

        for (String member : memberList) {
            System.out.println(member + " paid: " + displayMoney(memberBalances.get(member)));
        }

        long equalShare = totalAmount / totalMembers;
        long extraPaise = totalAmount % totalMembers;
        System.out.println("\n========== INDIVIDUAL BALANCES ==========");

        for (int i = 0; i < memberList.size(); i++) {
            String currentMember = memberList.get(i);
            long shareAmount = equalShare;

            if (i < extraPaise) {
                shareAmount++;
            }

            long amountPaid = memberBalances.get(currentMember);
            long finalBalance = amountPaid - shareAmount;
            memberBalances.put(currentMember, finalBalance);

            System.out.println("\nMember Name: " + currentMember);
            System.out.println("Total Paid: " + displayMoney(amountPaid));
            System.out.println("Equal Share: " + displayMoney(shareAmount));

            if (finalBalance > 0) {
                System.out.println("Amount to Receive: " + displayMoney(finalBalance));
            } else if (finalBalance < 0) {
                System.out.println("Amount to Pay: " + displayMoney(-finalBalance));
            } else {
                System.out.println("No pending amount!");
            }
        }

        System.out.println("\n========== FINAL SETTLEMENT ==========");

        ArrayList<String> peopleWhoOwe = new ArrayList<>();
        ArrayList<String> peopleToReceive = new ArrayList<>();

        for (String person : memberList) {
            long balance = memberBalances.get(person);

            if (balance < 0) {
                peopleWhoOwe.add(person);
            } else if (balance > 0) {
                peopleToReceive.add(person);
            }
        }

        int oweIndex = 0;
        int receiveIndex = 0;

        if (peopleWhoOwe.isEmpty() && peopleToReceive.isEmpty()) {
            System.out.println("Everyone has already paid their equal share!");
        } else {
            while (oweIndex < peopleWhoOwe.size()
                    && receiveIndex < peopleToReceive.size()) {

                String debtor = peopleWhoOwe.get(oweIndex);
                String receiver = peopleToReceive.get(receiveIndex);

                long payment = Math.min(
                        -memberBalances.get(debtor),
                        memberBalances.get(receiver)
                );

                if (payment > 0) {
                    System.out.println(debtor + " pays " + receiver + " : " + displayMoney(payment));
                }

                memberBalances.put(debtor, memberBalances.get(debtor) + payment);
                memberBalances.put(receiver, memberBalances.get(receiver) - payment);

                if (memberBalances.get(debtor) == 0) {
                    oweIndex++;
                }

                if (memberBalances.get(receiver) == 0) {
                    receiveIndex++;
                }
            }
        }

        System.out.println("\nMess expense calculation completed!");

        input.close();
    }
}
