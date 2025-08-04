import java.util.*;

public class NumberGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int min = 1, max = 100;
        int score = 0;

        while (true) {
            int number = rand.nextInt(max - min + 1) + min;
            int attempts = 5;
            boolean guessed = false;

            System.out.println("Guess the number between " + min + " and " + max + " (Attempts: " + attempts + ")");
            for (int i = 0; i < attempts; i++) {
                System.out.print("Enter your guess: ");
                int guess = sc.nextInt();

                if (guess == number) {
                    System.out.println("Correct! You guessed the number.");
                    guessed = true;
                    score++;
                    break;
                } else if (guess < number) {
                    System.out.println("Too low.");
                } else {
                    System.out.println("Too high.");
                }
            }

            if (!guessed) {
                System.out.println("Sorry! The correct number was: " + number);
            }

            System.out.println("Current Score: " + score);
            System.out.print("Play again? (yes/no): ");
            if (!sc.next().equalsIgnoreCase("yes")) break;
        }
        sc.close();
}
}