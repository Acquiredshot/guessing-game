import java.util.Random;

public class Game {
    private int number;
    private int guessNumber;
    private int prevGuessNumber;
    private int counter;

    public void generateNumberToBeGuessed() {
        Random rand = new Random();
        this.number = rand.nextInt(100) + 1; // 1 to 100
        this.counter = 0; // Reset counter for new game
        this.guessNumber = 0;
        this.prevGuessNumber = 0;
    }

    public void makeGuess(int guessNumber) {
        this.prevGuessNumber = this.guessNumber;
        this.guessNumber = guessNumber;
        this.counter++;
    }

    public boolean isCorrectGuess() {
        return this.guessNumber == this.number;
    }

    public int getCounter() {
        return this.counter;
    }

    public int getNumber() {
        return this.number;
    }

    public void displayWelcomeMessage() {
        System.out.println("Welcome to the Guessing Game!");
    }

    public void displayPleaseGuessMessage() {
        System.out.println("Please enter a number between 1 and 100:");
    }

    public void displayCorrectGuessMessage() {
        System.out.println("You guessed correctly!");
        if (counter <= 3) {
            System.out.println("Great work! You are a mathematical wizard.");
        } else if (counter >= 4 && counter <= 7) {
            System.out.println("Not too bad! You’ve got some potential");
        } else {
            System.out.println("What took you so long");
        }
    }

    public void displayGuessAgainMessage() {
        // High/Low Logic
        if (guessNumber > number) {
            System.out.println("Too high! Guess again.");
        } else {
            System.out.println("Too low! Guess again.");
        }

        // Warmer/Colder Logic
        if (counter > 1) {
            int currentDiff = Math.abs(number - guessNumber);
            int prevDiff = Math.abs(number - prevGuessNumber);

            if (currentDiff < prevDiff) {
                System.out.println("Warmer");
            } else if (currentDiff > prevDiff) {
                System.out.println("Colder");
            }
        }
    }
}
