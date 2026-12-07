import java.util.Random;
import java.util.Scanner;

public class Guess {
    boolean guess = false;
    Scanner sc = new Scanner(System.in);
    Random random = new Random();
    int randomNumber;
    int guessCounter = 1;
    int maxNumber;
    int userNumber;
    int userDifficulty;

    private void getDifficulty() {
        System.out.println("Select the game difficulty: \n[1] Easy\n[2] Medium\n[3] Hard");
        userDifficulty = sc.nextInt();
        while (userDifficulty < 1 || userDifficulty > 3) {
            System.out.println("Select the game difficulty: \n[1] Easy\n[2] Medium\n[3] Hard");
            userDifficulty = sc.nextInt();
        }
        if (userDifficulty == 1) {
            maxNumber = 10;
            randomNumber = random.nextInt(maxNumber + 1);
        } else if (userDifficulty == 2) {
            maxNumber = 50;
            randomNumber = random.nextInt(maxNumber + 1);
        } else if (userDifficulty == 3) {
            maxNumber = 100;
            randomNumber = random.nextInt(maxNumber + 1);
        } else {
            System.out.println("Select a difficulty level between 1-3");
        }
    }

    private boolean getGuess() {
        userNumber = sc.nextInt();
        if (userNumber == randomNumber) {
            return true;
        } else {
            return false;
        }
    }

    private void checkGuess() {
        System.out.println("Number Guessing Game");
        while(!getGuess()) {
            if (userNumber < 0 || userNumber > maxNumber) {
                System.out.println("Please type a number between 0 and " + maxNumber);
            } else if (userNumber != randomNumber) {
                System.out.println("Wrong! Try again!");
                guessCounter++;
                if (userNumber > randomNumber) {
                    System.out.println("Too high!");
                } else {
                    System.out.println("Too low!");
                }
            } else if (userNumber == randomNumber && guessCounter == 1) {
                System.out.println("First try! Good job!\nThe number was: " + randomNumber);
                break;
            } else {
                System.out.println("You guessed it! The number was: " + randomNumber+"\nand it took you " + guessCounter + " tries");
                break;
            }
        }
        if (guessCounter == 1) {
            System.out.println("First try! Good job!\nThe number was: " + randomNumber);
        } else {
            System.out.println("You guessed it! The number was: " + randomNumber+"\nand it took you " + guessCounter + " tries");
        }
    }

    public void run() {
        getDifficulty();
        checkGuess();
    }
}
