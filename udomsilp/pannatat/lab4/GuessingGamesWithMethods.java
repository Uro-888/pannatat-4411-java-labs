package udomsilp.pannatat.lab4;

import java.util.Scanner;

/**
 * GuessingGamesWithMethods is the guessinggame that you can play again by input
 * y or Y.
 *
 * @author Pannatat Udomsilp
 * @version 1.0
 */

public class GuessingGamesWithMethods {
    static int min;
    static int max;
    static int maxTries;
    static Scanner input = new Scanner(System.in);

    /**
     * main mathod that run the program.
     *
     * @param input from user
     */
    public static void main(String[] args) {
        configure();
        playGames(args);
    }

    /**
     * check the answer that are correct or not.
     *
     * @param the    guess from user
     * @param answer from genanswer
     * @return the value true or false
     */
    public static boolean checkGuess(int guess, int answer) {
        if (guess == answer) {
            System.out.println("Congratulations!");
            return true;
        } else if (guess < answer) {
            System.out.println("Try a higher number!");
            return false;
        } else {
            System.out.println("Try a lower number!");
            return false;
        }
    }

    /**
     * print the result when the game end.
     *
     * @param the boolean value from checkguess
     * @param the number of times that user guess
     * @param the answer from genanswer
     */
    public static void printResult(boolean correct, int numTries, int answer) {
        if (correct == true) {
            if (numTries == 1) {
                System.out.println("You have tried " + numTries + " time");
            } else {
                System.out.println("You have tried " + numTries + " times");
            }
        } else {
            System.out.println(
                    "You have tried " + numTries + " times. You ran out of guesses" + "\n" + "The answer is " + answer);
        }
    }

    /**
     * set the min and max and maximum of tries.
     */
    public static void configure() {
        System.out.print("Enter the min value:");
        min = input.nextInt();

        do {
            System.out.print("Enter the max value:");
            max = input.nextInt();
            if (max < min) {
                System.out.println("The max value must be at least equal to the min value");
            }
        } while (max < min);
        do {
            System.out.print("Enter the maximum number of tries:");
            maxTries = input.nextInt();
            if (maxTries <= 0) {
                System.out.println("The maximum number of tries must be greater than 0");
            }
        } while (maxTries <= 0);
    }

    /**
     * genanswer from input.
     *
     * @param input from user
     * @return the answer of the game
     */
    public static int genAnswer(String[] args) {
        int userAnswer = 0;
        if (args.length == 1) {
            userAnswer = Integer.parseInt(args[0]);

        } else if (args.length == 0) {
            userAnswer = min + (int) (Math.random() * (max - min + 1));
        } else {
            System.err.println("Error");
            System.exit(1);
        }
        return userAnswer;
    }

    /**
     * read the guess when user input guess.
     *
     * @return the guess from user
     */
    public static int readGuess() {
        int guess;
        do {
            System.out.print("Enter an integer between " + min + " and " + max + ":");
            guess = input.nextInt();
            if (guess < min || guess > max) {
                System.out.println("The number must be between " + min + " and " + max);
            }
        } while (guess < min || guess > max);
        return guess;
    }

    /**
     * method that assemble other method that important to play game.
     *
     * @param the answer of the game
     */
    public static void playGame(int answer) {
        System.out.println("Welcome to a number guessing game!");
        int i = 0;
        boolean correct;
        do {
            i++;
            int guess = readGuess();
            correct = checkGuess(guess, answer);
            if (correct == true) {
                break;
            }
        } while (i < maxTries);
        printResult(correct, i, answer);
    }

    /**
     * method that let the player choose to playagain or not.
     *
     * @return the value true or false
     */
    public static boolean playAgain() {
        System.out.print("Want to play again (Y or y):");
        String playAgain = input.next();
        if (playAgain.equals("y") || playAgain.equals("Y")) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * big method that assemble other method and method playagain.
     *
     * @param the input from user
     */
    public static void playGames(String[] args) {
        int trueAnswer = genAnswer(args);
        playGame(trueAnswer);
        boolean playagain = playAgain();
        if (playagain == true) {
            playGames(args);
        } else {
            System.out.println("Thank you for playing our games. Bye!");
        }
    }
}
