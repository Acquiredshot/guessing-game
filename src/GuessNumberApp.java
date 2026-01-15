import java.util.Scanner;

public class GuessNumberApp {
    public static void main(String[] args) {
        Game game = new Game();
        game.displayWelcomeMessage();
        
        Scanner scanner = new Scanner(System.in);
        String continueGame = "y";

        while (!continueGame.equalsIgnoreCase("n")) {
            game.generateNumberToBeGuessed();
            game.displayPleaseGuessMessage();
            
            boolean keepGuessing = true;
            while (keepGuessing) {
                // Check if user actually entered a number
                if (scanner.hasNextInt()) {
                    int guess = scanner.nextInt();
                    // Consume newline left-over
                    scanner.nextLine(); 
                    
                    game.makeGuess(guess);
                    
                    if (game.isCorrectGuess()) {
                        game.displayCorrectGuessMessage();
                        keepGuessing = false;
                    } else {
                         if (game.getCounter() >= 6) {
                             System.out.println("You have exceeded 6 tries. The correct number was " + game.getNumber());
                             keepGuessing = false;
                         } else {
                             game.displayGuessAgainMessage();
                         }
                    }
                } else {
                    System.out.println("Invalid input. Please enter a number.");
                    scanner.next(); // Consume invalid input
                }
            }
            
            System.out.println("\nWould you like to play again? (y/n)");
            continueGame = scanner.nextLine();
        }
        
        System.out.println("Bye - Thank you for playing hope you enjoyed the game!");
        scanner.close();
    }
}
