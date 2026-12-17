package udomsilp.pannatat.lab4;

import java.util.Scanner;

/**
 * NumberGuessingMethodGame is a game that make you guess the number between 1
 * to 20.
 *
 * @author Pannatat Udomsilp
 * @version 1.0
 */

public class NumberGuessingMethodGame {
    static final int MIN = 1;
    static final int MAX = 20;
    static final int MAX_TRIES = 5;
    static Scanner input = new Scanner(System.in);

    /**
     * main method that run program.
     *
     * @param the argument that user input.
     */
    public static void main(String[] args) {
        int answer = genAnswer(args);
        playGame(answer);
    }

    /**
     * generate answer if user didn't input args.
     *
     * @param the numbers to return as a answer.
     * @return the number is an answer of a game.
     */
    public static int genAnswer(String[] args) {
        int userAnswer = 0;
        if (args.length == 1) {
            userAnswer = Integer.parseInt(args[0]);

        } else if (args.length == 0) {
            userAnswer = MIN + (int) (Math.random() * (MAX - MIN + 1));
        } else {
            System.err.println("Error");
            System.exit(1);
        }
        return userAnswer;
    }

    /**
     * read guess from the user input.
     *
     * @return input from user
     */
    public static int readGuess() {
        System.out.print("Enter an integer between 1 and 20:");
        int guess = input.nextInt();
        return guess;
    }

    /**
     * check the guess that are equal to answer or not.
     *
     * @param the guess from user
     * @param the answer from genanswer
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
     * method that assemble method that important to play.
     *
     * @param the answer from genanswer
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
        } while (i < MAX_TRIES);
        printResult(correct, i, answer);
    }
}
