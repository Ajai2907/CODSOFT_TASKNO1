import java.util.Random;
import java.util.Scanner;
public class NumberGame {

    private static final String SEPARATOR = "================================";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int totalRoundsWon = 0;
        int totalScore = 0;
        String playAgain;

        System.out.println(SEPARATOR);
        System.out.println("       WELCOME TO NUMBER GAME");
        System.out.println(SEPARATOR);

        do {

            int number = random.nextInt(100) + 1;
            int attempts = 0;
            int maxAttempts = 7;
            boolean guessedCorrectly = false;

            System.out.println("\nGuess a number between 1 and 100.");
            System.out.println("You have " + maxAttempts + " attempts.");

            while (attempts < maxAttempts) {

                System.out.print("\nEnter your guess: ");
                int guess = sc.nextInt();

                attempts++;

                if (guess == number) {

                    System.out.println("Correct! You guessed the number.");
                    System.out.println("Attempts taken: " + attempts);

                    guessedCorrectly = true;
                    totalRoundsWon++;

                    int score = (maxAttempts - attempts + 1) * 10;
                    totalScore += score;

                    System.out.println("Your score for this round: " + score);

                    break;

                } else if (guess > number) {

                    System.out.println("Too high! Try again.");

                } else {

                    System.out.println("Too low! Try again.");

                }

                System.out.println("Attempts remaining: " + (maxAttempts - attempts));
            }

            if (!guessedCorrectly) {

                System.out.println("\nYou have used all your attempts.");
                System.out.println("The correct number was: " + number);

            }

            System.out.print("\nDo you want to play another round? (yes/no): ");
            playAgain = sc.next();

        } while (playAgain.equalsIgnoreCase("yes"));

        System.out.println("\n================================");
        System.out.println("          FINAL RESULTS");
        System.out.println(SEPARATOR);

        System.out.println("Total rounds won: " + totalRoundsWon);
        System.out.println("Total score: " + totalScore);

        System.out.println("\nThank you for playing!");

        sc.close();
    }
}