package NumberGuessingGame; // Is package ke naam ka matching folder hona chahiye

import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
  private final Scanner sc = new Scanner(System.in);
  private final Random rand = new Random();

  private int totalRounds = 0;
  private int roundsWon = 0;

  public static void main(String[] args) {
    NumberGuessingGame game = new NumberGuessingGame();

    System.out.println("====================================");
    System.out.println("       Number Guessing Game");
    System.out.println("====================================");

    boolean playAgain = true;

    while (playAgain) {
      int[] settings = game.chooseDifficulty();
      game.playRound(settings[0], settings[1]);
      playAgain = game.askPlayAgain();
    }

    System.out.println("\n----------- FINAL SUMMARY -----------");
    System.out.println("Rounds played: " + game.totalRounds);
    System.out.println("Rounds won: " + game.roundsWon);
    System.out.println("Rounds lost: " + (game.totalRounds - game.roundsWon));
  }

  private int[] chooseDifficulty() {
    while (true) {
      System.out.println("\nChoose difficulty:");
      System.out.println("1. Easy   (1-50, 10 attempts)");
      System.out.println("2. Medium (1-100, 7 attempts)");
      System.out.println("3. Hard   (1-200, 5 attempts)");
      System.out.print("Enter choice (1/2/3): ");

      String input = sc.nextLine().trim();

      switch (input) {
        case "1":
          return new int[] { 50, 10 };
        case "2":
          return new int[] { 100, 7 };
        case "3":
          return new int[] { 200, 5 };
        default:
          System.out.println("Invalid choice. Please enter 1, 2, or 3.");
      }
    }
  }

  private void playRound(int max, int maxAttempts) {
    int target = rand.nextInt(max) + 1; // 1 se max tak
    int attempts = 0;
    boolean guessed = false;

    totalRounds++;

    System.out.println("\nRound " + totalRounds + " started!");
    System.out.println("I picked a number between 1 and " + max
        + ". You have " + maxAttempts + " attempts.");

    while (attempts < maxAttempts) {
      System.out.print("Attempt " + (attempts + 1) + "/" + maxAttempts
          + " — Enter your guess: ");

      String input = sc.nextLine().trim();
      int guess;

      try {
        guess = Integer.parseInt(input);
      } catch (NumberFormatException e) {
        System.out.println("Please enter a valid number!");
        continue;
      }

      if (guess < 1 || guess > max) {
        System.out.println("Number must be between 1 and " + max + "!");
        continue;
      }

      attempts++;

      if (guess > target) {
        System.out.println("Too high!");
      } else if (guess < target) {
        System.out.println("Too low!");
      } else {
        guessed = true;
        roundsWon++;
        System.out.println("Correct! You guessed it in " + attempts + " attempts.");
        break;
      }
    }

    if (!guessed) {
      System.out.println("You lost! The number was " + target + ".");
    }
  }

  private boolean askPlayAgain() {
    while (true) {
      System.out.print("\nPlay again? (yes/no): ");
      String answer = sc.nextLine().trim().toLowerCase();

      if (answer.equals("yes") || answer.equals("y")) {
        return true;
      } else if (answer.equals("no") || answer.equals("n")) {
        return false;
      }

      System.out.println("Please type yes or no.");
    }
  }
}