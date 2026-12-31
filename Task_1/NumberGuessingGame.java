package Task_1;

import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int secret = new Random().nextInt(100) + 1;   // 1 to 100
        int guess = 0;
        int attempts = 0;

        System.out.println("I picked a number from 1 to 100. Can you find it?");

        while (guess != secret) {
            System.out.print("Your guess: ");
            attempts++;

            if (!input.hasNextInt()) {                // not a whole number
                System.out.println("Please type a whole number.");
                input.next();                         // throw away the bad input
                continue;
            }

            guess = input.nextInt();

            if (guess < 1 || guess > 100) {           // outside the range
                System.out.println("Invalid! Please select within range (1-100).");
                continue;                             // ask again
            }

            if (guess == secret) {
                System.out.println("Correct!");
            } else {
                String direction = (guess > secret) ? "Too high" : "Too low";
                String hint = (Math.abs(guess - secret) <= 5) ? " (very close!)" : "";
                System.out.println(direction + hint);
            }
        }

        System.out.println("You took " + attempts + " attempts.");

        if (attempts <= 7) {
            System.out.println("Rank: Mind Reader");
        } else if (attempts <= 12) {
            System.out.println("Rank: Smart Guesser");
        } else {
            System.out.println("Rank: Keep Practising");
        }

        input.close();
    }
}