import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int highScore = 0;
        int randomNumber = random.nextInt(100);
        boolean guess = false;
        System.out.println("Number Guessing Game");

        while(!guess) {
            System.out.println("Guess the number: ");
            int userGuess = sc.nextInt();
            if (userGuess < 0) {
                System.out.println("Type a positive number!");
            }

            if (userGuess == randomNumber) {
                System.out.println("Correct! The number was: " + randomNumber);
                ++highScore;
                guess = true;
                if (guess) {
                    System.out.println("[1] Guess the number");
                    System.out.println("[2] Check your highscore");
                    System.out.println("[3] Exit");
                    int userMenu = sc.nextInt();
                    if (userMenu == 1) {
                        guess = false;
                        randomNumber = random.nextInt(100);
                    } else if (userMenu == 2) {
                        System.out.println("Your highscore is: " + highScore);
                        guess = false;
                        randomNumber = random.nextInt(100);
                    } else if (userMenu == 3) {
                        System.out.println("See you next time!");
                        break;
                    }
                }
            } else if (userGuess > randomNumber) {
                System.out.println("Too high!");
            } else {
                System.out.println("Too low!");
            }
        }
    }
}
