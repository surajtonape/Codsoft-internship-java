package NumberGame;

import java.util.Random;
import java.util.Scanner;

public class NumberGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int totalScore = 0;
        char playAgain;

        System.out.println("===== NUMBER GAME =====");

        do {

            int randomNumber = random.nextInt(100) + 1;
            int maxAttempts = 5;
            int attempts = 0;
            boolean guessedCorrectly = false;

            System.out.println("\nGuess the number between 1 and 100");
            System.out.println("You have only " + maxAttempts + " attempts.");

            while (attempts < maxAttempts) {

                System.out.print("Enter your guess: ");
                int userGuess = sc.nextInt();

                attempts++;

                if (userGuess == randomNumber) {

                    System.out.println("Correct! You guessed the number.");
                    guessedCorrectly = true;

                    int roundScore = (maxAttempts - attempts + 1) * 10;
                    totalScore += roundScore;

                    System.out.println("Round Score: " + roundScore);

                    break;
                }

                else if (userGuess > randomNumber) {
                    System.out.println("Too High!");
                }

                else {
                    System.out.println("Too Low!");
                }

                System.out.println("Attempts Left: "
                        + (maxAttempts - attempts));
            }

            if (!guessedCorrectly) {
                System.out.println("\nYou lost!");
                System.out.println("Correct Number was: "
                        + randomNumber);
            }

            System.out.println("Total Score: " + totalScore);

            System.out.print("\nDo you want to play again? (Y/N): ");
            playAgain = sc.next().charAt(0);

        } while (playAgain == 'Y' || playAgain == 'y');

        System.out.println("\nThanks for playing!");
        sc.close();
    }
}