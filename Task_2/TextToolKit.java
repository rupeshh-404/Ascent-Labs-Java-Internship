package Task_2;

import java.util.Scanner;

public class TextToolKit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String choice = "yes";

        // Keep going until the user says no
        while (choice.equals("yes")) {
            String sentence = readSentence(input);
            analyse(sentence);
            choice = readChoice(input);
        }

        System.out.println("Thank you for using Text Toolkit!");
        input.close();
    }

    // Ask again until the sentence is valid
    static String readSentence(Scanner input) {
        while (true) {
            System.out.print("\nEnter a sentence: ");
            String sentence = input.nextLine().trim();

            if (sentence.isEmpty()) {
                System.out.println("Error: the sentence cannot be empty.");
            } else if (!sentence.matches(".*[a-zA-Z].*")) {
                System.out.println("Error: please include at least one letter.");
            } else if (sentence.length() > 200) {
                System.out.println("Error: please keep it within 200 characters.");
            } else {
                return sentence;
            }
        }
    }

    // Ask again until the answer is yes or no
    static String readChoice(Scanner input) {
        while (true) {
            System.out.print("\nTry a new sentence? (yes/no): ");
            String choice = input.nextLine().trim().toLowerCase();

            if (choice.equals("yes") || choice.equals("no")) {
                return choice;
            }
            System.out.println("Error: type only yes or no.");
        }
    }

    // Find and show all four results
    static void analyse(String sentence) {
        String reversed = "";   // the sentence backwards
        String clean = "";      // only letters and digits, in lowercase
        String backClean = "";  // "clean" backwards
        int vowels = 0;

        // 1. Visit every character once
        for (int i = 0; i < sentence.length(); i++) {
            char ch = sentence.charAt(i);
            reversed = ch + reversed;  // adding in front reverses the text

            char small = Character.toLowerCase(ch);
            if ("aeiou".indexOf(small) != -1) {
                vowels++;
            }
            if (Character.isLetterOrDigit(small)) {
                clean = clean + small;
                backClean = small + backClean;
            }
        }

        // 2. Palindrome: same forwards and backwards
        boolean isPalindrome = !clean.isEmpty() && clean.equals(backClean);

        // 3. Word count, character count and longest word
        String longest = "";
        int words = 0;
        int characters = 0;
        for (String word : sentence.split("\\s+")) {
            // remove special characters only from the start and end of a word
            word = word.replaceAll("^[^a-zA-Z0-9]+|[^a-zA-Z0-9]+$", "");
            if (word.isEmpty()) {
                continue;  // it was only symbols, so it is not a word
            }
            words++;
            characters += word.length();
            if (word.length() > longest.length()) {
                longest = word;
            }
        }

        // 4. Show all results together
        System.out.println("\n===== TEXT REPORT =====");
        System.out.println("Uppercase    : " + sentence.toUpperCase());
        System.out.println("Lowercase    : " + sentence.toLowerCase());
        System.out.println("Reversed     : " + reversed);
        System.out.println("Palindrome?  : " + (isPalindrome ? "Yes" : "No"));
        System.out.println("Word count   : " + words);
        System.out.println("Characters   : " + characters);
        System.out.println("Vowel count  : " + vowels);
        System.out.println("Longest word : " + longest + " (" + longest.length() + " characters)");
        System.out.println("=======================");
    }
}