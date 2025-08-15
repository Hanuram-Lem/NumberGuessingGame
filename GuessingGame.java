import java.util.Random;
import java.util.Scanner;

public class GuessingGame {
    private static final int MIN = 1;
    private static final int MAX = 100;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("🎯 Welcome to Number Guessing Game!");
        boolean playAgain = true;

        while (playAgain) {
            int target = rand.nextInt(MAX - MIN + 1) + MIN;
            int attempts = 0;
            System.out.println("\nI've picked a number between " + MIN + " and " + MAX + ". Try to guess it!");

            while (true) {
                System.out.print("Enter your guess: ");
                Integer guess = readInt(sc);
                if (guess == null) {
                    System.out.println("Please enter a valid integer.");
                    continue;
                }
                if (guess < MIN || guess > MAX) {
                    System.out.println("Keep it between " + MIN + " and " + MAX + "!");
                    continue;
                }

                attempts++;
                if (guess == target) {
                    System.out.println("✅ Correct! You got it in " + attempts + " attempts.");
                    break;
                } else if (guess < target) {
                    System.out.println("🔼 Too low. Try a higher number.");
                } else {
                    System.out.println("🔽 Too high. Try a lower number.");
                }
            }

            System.out.print("Play again? (y/n): ");
            playAgain = sc.next().trim().toLowerCase().startsWith("y");
        }

        System.out.println("Thanks for playing! 👋");
    }

    private static Integer readInt(Scanner sc) {
        if (sc.hasNextInt()) {
            return sc.nextInt();
        } else {
            sc.next();
            return null;
        }
    }
}
