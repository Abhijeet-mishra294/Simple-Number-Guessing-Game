import java.util.Scanner;
import java.util.Random;

public class Main {

    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 100;
    private static final int MAX_ATTEMPTS = 10;
    public static void main(String[] args) {
        // Initialize tools
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        int targetNumber = random.nextInt(MAX_NUMBER - MIN_NUMBER + 1) + MIN_NUMBER;
        int attemptsLeft = MAX_ATTEMPTS;
        boolean guessedCorrectly = false;

        System.out.println("--- Number Guessing Game ---");
        System.out.printf("I have generated a number between %d and %d.\n", MIN_NUMBER, MAX_NUMBER);
        System.out.printf("You have %d attempts to guess it.\n", MAX_ATTEMPTS);
        System.out.println("Enter 'exit' at any time to quit.");
        System.out.println("----------------------------");

        // Main game loop
        while (attemptsLeft > 0 && !guessedCorrectly) {
            System.out.printf("\nAttempts left: %d. Enter your guess: ", attemptsLeft);
            
            // Check for exit command
            if (scanner.hasNext("exit")) {
                break;
            }
            
            // Check if the next token is a valid integer
            if (scanner.hasNextInt()) {
                int userGuess = scanner.nextInt();
                
                // Input validation for range
                if (userGuess < MIN_NUMBER || userGuess > MAX_NUMBER) {
                    System.out.printf("Guess out of range! Please enter a number between %d and %d.\n", MIN_NUMBER, MAX_NUMBER);
                    continue; 
                }
                
                attemptsLeft--; 
                if (userGuess < targetNumber) {
                    System.out.println("Too low! Try a higher number.");
                } else if (userGuess > targetNumber) {
                    System.out.println("Too high! Try a lower number.");
                } else {
                    guessedCorrectly = true;
                }
                
            } else {
                // Handle non-integer input
                System.out.println("Invalid input. Please enter a whole number.");
                scanner.next(); // Consume the invalid input
            }
        }

        // Game conclusion
        System.out.println("\n----------------------------");
        if (guessedCorrectly) {
            System.out.printf("Congratulations! You guessed the number %d in %d attempts.\n", 
                               targetNumber, MAX_ATTEMPTS - attemptsLeft);
        } else if (attemptsLeft == 0) {
            System.out.printf("Game Over! You ran out of attempts. The number was %d.\n", targetNumber);
        } else {
            // User typed 'exit'
            System.out.println("Exiting game early.");
        }

        scanner.close(); // Close the scanner
        System.out.println("Thank you for playing. Goodbye!");
    }
}