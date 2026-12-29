
package Task_2;

import java.util.Scanner;

public class TextToolKit {

    public static void countCharacters(String inputText) {

        if (inputText.trim().isEmpty()) {
            System.out.println("Number of characters: 0");
            return;
        }

        int count = 0;

        for (int i = 0; i < inputText.length(); i++) {

            char ch = inputText.charAt(i);

            if (Character.isLetterOrDigit(ch)) {
                count++;
            }
        }

        System.out.println("Number of characters " + count);
    }

    public static void countWords(String inputText) {

        if (inputText.trim().isEmpty()) {
            System.out.println("Number of words: 0");
            return;
        }

        String[] words = inputText.trim().split("\\s+");

        int count = 0;

        for (String word : words) {

            word = word.replaceAll("[^a-zA-Z0-9]", "");

            if (!word.isEmpty()) {
                count++;
            }
        }

        System.out.println("Number of words: " + count);
    }

    public static void findLongestWord(String inputText) {

        String[] words = inputText.split("\\s+");
        String longest = "";

        for (String currentWord : words) {
            currentWord = currentWord.replaceAll("^[^a-zA-Z0-9]+|[^a-zA-Z0-9]+$", "");

            if (currentWord.length() > longest.length()) {
                longest = currentWord;
            }
        }

        if (longest.isEmpty()) {
            System.out.println("The text has no valid word.");
        } else {
            System.out.println("The longest word is: " + longest);
            System.out.println("It has " + longest.length() + " characters.");
        }
    }

    public static void convertToUppercase(String inputText) {
        System.out.println("In capital letters: " + inputText.toUpperCase());
    }

    public static void convertToLowercase(String inputText) {
        System.out.println("In small letters: " + inputText.toLowerCase());
    }

    public static void reverseSentence(String inputText) {
        String backwards = new StringBuilder(inputText).reverse().toString();
        System.out.println("Text written backwards: " + backwards);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("********************************");
        System.out.println("     WELCOME TO TEXT TOOLKIT");
        System.out.println("********************************");

        System.out.print("Type a sentence to begin: ");
        String userText = input.nextLine();

        int option;

        do {

            System.out.println("\n------ Choose an Operation ------");
            System.out.println("1. Character count");
            System.out.println("2. Word count");
            System.out.println("3. Longest word");
            System.out.println("4. Change to capital letters");
            System.out.println("5. Change to small letters");
            System.out.println("6. Reverse the text");
            System.out.println("7. Type a new sentence");
            System.out.println("8. Quit");

            System.out.print("\nYour option: ");

            if (input.hasNextInt()) {
                option = input.nextInt();
                input.nextLine();
            } else {
                System.out.println("That is not a number. Use 1 to 8.");
                input.nextLine();
                option = 0;
                continue;
            }

            switch (option) {
                case 1:
                    countCharacters(userText);
                    break;
                case 2:
                    countWords(userText);
                    break;
                case 3:
                    findLongestWord(userText);
                    break;
                case 4:
                    convertToUppercase(userText);
                    break;
                case 5:
                    convertToLowercase(userText);
                    break;
                case 6:
                    reverseSentence(userText);
                    break;
                case 7:
                    System.out.print("Type the new sentence: ");
                    userText = input.nextLine();
                    System.out.println("Your sentence has been updated.");
                    break;
                case 8:
                    System.out.println("Goodbye, and thanks for using Text Toolkit!");
                    break;
                default:
                    System.out.println("No such option. Pick from 1 to 8.");
            }

        } while (option != 8);

        input.close();
    }
}
