import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        boolean keepPlaying = true; 
        
        while (keepPlaying) {
            System.out.println("Hello, Welcome to the Number guessing game");
            System.out.println("Please choose a mode:");
            System.out.println("- easy");
            System.out.println("- normal");
            System.out.println("- hard");
            System.out.print("Mode (or 'exit' to quit entirely): ");
            
            String mode = scanner.nextLine().toLowerCase().trim();
            
            if (mode.equals("exit") || mode.equals("quit")) {
                System.out.println("Thanks for playing! Goodbye.");
                break;
            }
            
            int maxNumber = 0;
            int chances = 0;
            int hints = 0;
            int warmThreshold = 0;
            int coldThreshold = 0; 
            
            switch (mode) {
                case "easy":
                    maxNumber = 100;
                    chances = 10;
                    hints = 5;
                    warmThreshold = 5;    
                    coldThreshold = 25;  
                    break;
                case "normal":
                    maxNumber = 500;
                    chances = 5;
                    hints = 3;
                    warmThreshold = 25;  
                    coldThreshold = 100; 
                    break;
                case "hard":
                    maxNumber = 1000;
                    chances = 3;
                    hints = 1;
                    warmThreshold = 50;  
                    coldThreshold = 250; 
                    break;
                default:
                    System.out.println("Invalid mode selected. Please try again.\n");
                    continue;
            }
            
            int targetNumber = random.nextInt(maxNumber) + 1;
            boolean hasWon = false;
            boolean exitedEarly = false; 
            
            System.out.println("\nI have picked a number between 1 and " + maxNumber + ".");
            System.out.println("You have " + chances + " chances and " + hints + " hints.");
            
            while (chances > 0) {
                System.out.print("\nEnter your guess (type 'hint' for a clue, or 'exit' to quit round): ");
                String input = scanner.nextLine().toLowerCase().trim();
                
                if (input.equals("exit") || input.equals("quit")) {
                    System.out.println("Exiting the current round...");
                    exitedEarly = true; 
                    break; 
                }
                
                if (input.equals("hint")) {
                    if (hints > 0) {
                        hints--;
                        provideHint(targetNumber, hints, mode);
                        System.out.println("Hints remaining: " + hints);
                    } else {
                        // NEW: Updated message to tell the player not to type hint anymore
                        System.out.println("You are out of hints! Please do not type 'hint' anymore.");
                    }
                    continue;
                }
                
                int guess;
                try {
                    guess = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number, 'hint', or 'exit'.");
                    continue;
                }
                
                if (guess < 1) {
                    System.out.println("Please do not guess a number less than 1. Try again.");
                    continue; 
                }
                
                if (guess > maxNumber) {
                    System.out.println("Please do not guess a number higher than " + maxNumber + " for this mode. Try again.");
                    continue;
                }
                
                if (guess == targetNumber) {
                    hasWon = true;
                    break; 
                } else {
                    chances--;
                    if (chances > 0) {
                        if (guess < targetNumber) {
                            System.out.println("Incorrect! Try guessing higher.");
                        } else {
                            System.out.println("Incorrect! Try guessing lower.");
                        }
                        
                        int difference = Math.abs(targetNumber - guess);
                        
                        if (difference <= warmThreshold) {
                            System.out.println("🔥 WARMER! You are very close!");
                        } else if (difference >= coldThreshold) {
                            System.out.println("🧊 COLDER! You are quite far off."); 
                        }
                        
                        System.out.println("Chances remaining: " + chances);
                    }
                }
            }
            
            System.out.println();
            
            if (!exitedEarly) {
                if (hasWon) {
                    System.out.println("Congratulations");
                } else {
                    System.out.println("Too bad");
                    System.out.println("The correct number was: " + targetNumber);
                }
            }
            
            System.out.print("\nWould you like to play again? (yes/no): ");
            String playAgain = scanner.nextLine().toLowerCase().trim();
            
            if (playAgain.equals("no") || playAgain.equals("n")) {
                System.out.println("Thanks for playing! Goodbye.");
                keepPlaying = false; 
            } else {
                System.out.println("Restarting game...\n");
                System.out.println("--------------------------------------------------");
            }
        }
        
        scanner.close();
    }
    
    private static void provideHint(int targetNumber, int hintsLeft, String mode) {
        if (mode.equals("easy")) {
            switch (hintsLeft) {
                case 4: 
                    if (targetNumber > 50) {
                        System.out.println("[EASY HINT] The number is greater than 50.");
                    } else {
                        System.out.println("[EASY HINT] The number is 50 or less.");
                    }
                    break;
                case 3: 
                    if (targetNumber % 2 == 0) {
                        System.out.println("[EASY HINT] The number is Even.");
                    } else {
                        System.out.println("[EASY HINT] The number is Odd.");
                    }
                    break;
                case 2: 
                    if (targetNumber % 10 == 0) {
                        System.out.println("[EASY HINT] The number ends in a zero (10, 20, 30...).");
                    } else {
                        System.out.println("[EASY HINT] The number does NOT end in a zero.");
                    }
                    break;
                case 1: 
                    int tens = targetNumber / 10;
                    System.out.println("[EASY HINT] The number is in the " + (tens * 10) + "s.");
                    break;
                case 0: 
                    if (targetNumber % 5 == 0) {
                        System.out.println("[EASY HINT] The number is a multiple of 5.");
                    } else {
                        System.out.println("[EASY HINT] The number is NOT a multiple of 5.");
                    }
                    break;
            }
        } else if (mode.equals("hard")) {
            int sumOfDigits = 0;
            int temp = targetNumber;
            
            while (temp > 0) {
                sumOfDigits += temp % 10;
                temp /= 10;
            }
            
            System.out.println("[HARD HINT] Cryptic Clue: The sum of the digits of the target number is " + sumOfDigits + ".");
            
        } else if (mode.equals("normal")) {
            switch (hintsLeft) {
                case 2: 
                    if (targetNumber > 250) {
                        System.out.println("[NORMAL HINT] The number is in the upper half (251 - 500).");
                    } else {
                        System.out.println("[NORMAL HINT] The number is in the lower half (1 - 250).");
                    }
                    break;
                case 1: 
                    if (targetNumber % 10 == 0) {
                        System.out.println("[NORMAL HINT] The number is a multiple of 10.");
                    } else {
                        System.out.println("[NORMAL HINT] The number is NOT a multiple of 10.");
                    }
                    break;
                case 0: 
                    if (targetNumber % 2 == 0) {
                        System.out.println("[NORMAL HINT] The target number is Even.");
                    } else {
                        System.out.println("[NORMAL HINT] The target number is Odd.");
                    }
                    break;
            }
        } else {
            System.out.println("[HINT] Keep trying your best!");
        }
    }
}