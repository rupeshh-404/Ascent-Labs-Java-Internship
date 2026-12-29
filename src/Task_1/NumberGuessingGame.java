
package Task_1;

import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Random random = new Random();

        String playAgain;

        System.out.println("======================");
        System.out.println("Number Guessing Game");
        System.out.println("======================");

        do {
            int secretNumber = random.nextInt(100) + 1;
            int attempts = 0;
            int guess;

            System.out.println("\nI have selected a number between 1 and 100.");
            System.out.println("Try to guess the number.");

            while (true) {

                System.out.println("\nEnter your guess:");

                if (input.hasNextInt()) {
                    guess = input.nextInt();
                    input.nextLine();

                    attempts++;

                    if (guess < 1 || guess > 100) {
                        System.out.println("Please enter a number between 1 and 100.");
                    }
                    else if (guess > secretNumber) {
                        System.out.println("Too High! Please try a smaller number.");
                    }
                    else if (guess < secretNumber) {
                        System.out.println("Too Low! Please try a bigger number.");
                    }
                    else {
                        System.out.println("\nCongratulations! You guessed the correct number.");
                        System.out.println("The secret number was: " + secretNumber);
                        System.out.println("Total attempts: " + attempts);

                        break;
                    }

                } else {
                    System.out.println("Invalid input! Please enter numbers only.");
                    input.nextLine();
                }
            }

            while (true) {
                System.out.println("\nDo you want to play again? (Yes / No):");
                playAgain = input.nextLine().trim();

                if (playAgain.equalsIgnoreCase("Yes") ||
                        playAgain.equalsIgnoreCase("No")) {
                    break;
                }

                System.out.println("Please enter Yes or No.");
            }

        } while (playAgain.equalsIgnoreCase("Yes"));

        System.out.println("\nThanks for playing the Number Guessing Game!");

        input.close();
    }
}
