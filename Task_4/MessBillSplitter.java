package Task_4;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

// One entry in the expense log
class Expense {
    String payer;
    String item;
    long paise;  // money is stored in paise to avoid decimal errors

    Expense(String payer, String item, long paise) {
        this.payer = payer;
        this.item = item;
        this.paise = paise;
    }
}

public class MessBillSplitter {
    static ArrayList<String> names = new ArrayList<>();
    static ArrayList<Expense> expenses = new ArrayList<>();
    // positive = should get money back, negative = has to pay
    static HashMap<String, Long> balances = new HashMap<>();

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        addRoommates(input);
        int choice = 0;

        while (choice != 4) {
            System.out.println("\n=== MESS BILL SPLITTER ===");
            System.out.println("1. Add expense");
            System.out.println("2. Show all expenses");
            System.out.println("3. Show who owes whom");
            System.out.println("4. Exit");
            choice = readNumber(input, "Choose (1-4): ", 1, 4);

            if (choice == 1) {
                addExpense(input);
            } else if (choice == 2) {
                showExpenses();
            } else if (choice == 3) {
                showSettlement();
            }
        }
        System.out.println("Goodbye!");
        input.close();
    }

    static void addRoommates(Scanner input) {
        int count = readNumber(input, "How many people share the bills (2-20)? ", 2, 20);
        while (names.size() < count) {
            String name = readText(input, "Name of person " + (names.size() + 1) + ": ");
            if (!name.matches("[a-zA-Z ]+")) {
                System.out.println("Error: use only letters and spaces.");
            } else if (findName(name) != null) {
                System.out.println("Error: this name is already added.");
            } else {
                names.add(name);
                balances.put(name, 0L);
            }
        }
    }

    static void addExpense(Scanner input) {
        String payer = findName(readText(input, "Who paid? "));
        if (payer == null) {
            System.out.println("Error: no such person. Choose from " + names);
            return;
        }
        long paise = readAmount(input);
        String item = readText(input, "For what? ");

        expenses.add(new Expense(payer, item, paise));
        updateBalances(payer, paise);
        System.out.println("Expense added and split among " + names.size() + " people.");
    }

    static void updateBalances(String payer, long paise) {
        long share = paise / names.size();
        long extra = paise % names.size();  // leftover paise

        // the payer gets credit for the full amount
        balances.put(payer, balances.get(payer) + paise);

        // everyone, including the payer, is charged one share
        for (int i = 0; i < names.size(); i++) {
            long cost = share + (i < extra ? 1 : 0);
            String name = names.get(i);
            balances.put(name, balances.get(name) - cost);
        }
    }

    static void showExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses yet.");
            return;
        }
        long total = 0;
        for (Expense e : expenses) {
            System.out.println(e.payer + " paid " + rupees(e.paise) + " for " + e.item);
            total += e.paise;
        }
        System.out.println("Total spent: " + rupees(total));
    }

    static void showSettlement() {
        // work on a copy so the real balances stay unchanged
        HashMap<String, Long> left = new HashMap<>(balances);
        boolean anyDue = false;

        for (String debtor : names) {
            for (String creditor : names) {
                if (left.get(debtor) < 0 && left.get(creditor) > 0) {
                    long pay = Math.min(-left.get(debtor), left.get(creditor));
                    System.out.println(debtor + " owes " + creditor + " " + rupees(pay));
                    left.put(debtor, left.get(debtor) + pay);
                    left.put(creditor, left.get(creditor) - pay);
                    anyDue = true;
                }
            }
        }
        if (!anyDue) {
            System.out.println("All settled. Nobody owes anything.");
        }
    }

    static String rupees(long paise) {
        return String.format("Rs. %.2f", paise / 100.0);
    }

    // Returns the saved spelling of a name, or null if not found
    static String findName(String typed) {
        for (String name : names) {
            if (name.equalsIgnoreCase(typed)) {
                return name;
            }
        }
        return null;
    }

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

    static int readNumber(Scanner input, String message, int min, int max) {
        while (true) {
            String text = readText(input, message);
            if (text.matches("\\d{1,3}")) {
                int number = Integer.parseInt(text);
                if (number >= min && number <= max) {
                    return number;
                }
            }
            System.out.println("Error: enter a number from " + min + " to " + max + ".");
        }
    }

    // Accepts amounts like 250 or 99.50 and returns paise
    static long readAmount(Scanner input) {
        while (true) {
            String text = readText(input, "Amount in Rs.: ");
            if (text.matches("\\d{1,6}(\\.\\d{1,2})?")) {
                long paise = Math.round(Double.parseDouble(text) * 100);
                if (paise > 0) {
                    return paise;
                }
            }
            System.out.println("Error: enter a positive amount, such as 250 or 99.50.");
        }
    }
}