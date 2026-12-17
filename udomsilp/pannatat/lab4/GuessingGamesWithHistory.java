package udomsilp.pannatat.lab4;

import java.util.Arrays;
import java.util.Scanner;

/**
 * GuessingGamesWithHistory is the guessing game that show the history of guess
 * from last game.
 *
 * @author Pannatat Udomsilp
 * @version 1.0
 */
public class GuessingGamesWithHistory {
    static int min;
    static int max;
    static int maxTries;
    static Scanner input = new Scanner(System.in);

    /**
     * main method that run the program.
     *
     * @param input from user
     */
    public static void main(String[] args) {
        configure();
        playGames(args);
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
     * check the answer that equal answer from history or not .
     *
     * @param the guess from user
     * @param the number of times that user tries
     * @param the guesses from user history
     * @return the value true or false
     */
    public static boolean hasGuessed(int[] guesses, int numGuesses, int guess) {
        for (int i = 0; i < numGuesses; i++) {
            if (guesses[i] == guess) {
                return true;
            }
        }
        return false;
    }

    /**
     * sort the array from min to max.
     *
     * @param values the array to check
     * @return the array that already sort
     */
    public static int[] sortAscending(int[] values) {
        int lastIndex = values.length - 1;
        for (int lastplace = lastIndex; lastplace >= 1; lastplace--) {
            int maxLoc = 0;
            for (int j = 1; j <= lastplace; j++) {
                if (values[j] > values[maxLoc])
                    maxLoc = j;
            }
            int tmp = values[lastplace];
            values[lastplace] = values[maxLoc];
            values[maxLoc] = tmp;
        }
        return values;
    }

    /**
     * method that assemble other method that important to play game.
     *
     * @param the answer of the game
     * @return the array that are not sort
     */
    public static int[] playGame(int answer) {
        System.out.println("Welcome to a number guessing game!");
        int i = 0;
        int[] guesses = new int[maxTries];
        boolean correct = false;
        boolean check;
        int guess;
        do {
            i++;
            guess = readGuess();
            check = hasGuessed(guesses, i - 1, guess);
            if (check == true) {
                System.out.println(" You already guessed " + guess + ". Try another number.");
                i--;
                continue;
            }
            correct = checkGuess(guess, answer);
            if (correct == true) {
                guesses[i - 1] = guess;
                break;
            }
            guesses[i - 1] = guess;
        } while (i < maxTries);
        printResult(correct, i, answer);
        int[] copyGuesses = Arrays.copyOf(guesses, i);
        System.out.println("Your guesses from lowest to highest: " + Arrays.toString(sortAscending(copyGuesses)));
        return guesses;
    }

    /**
     * show all guess from history.
     *
     * @param values the array of the guesses
     */
    public static void displayGuesses(int[] guesses) {
        for (int i = 0; i < guesses.length; i++) {
            System.out.println("Guess " + (i + 1) + ": " + guesses[i]);
        }

    }

    /**
     * show only guess that user want to know.
     *
     * @param values the array of the guesses
     */
    public static void lookUpGuess(int[] guesses) {
        int index;
        System.out.print("Enter a guess number to see it (1-" + guesses.length + "):");
        index = input.nextInt();
        if (index < 1 || index > guesses.length) {
            System.out.println("The guess number must be between 1 and " + guesses.length);
        } else {
            System.out.println("Guess " + index + ": " + guesses[index - 1]);
        }
    }

    /**
     * method that let the player choose the option.
     *
     * @param values the array of the guesses
     */
    public static void reviewGuesses(int[] guesses) {
        boolean answer = true;
        do {
            System.out.print("Review your guesses (a = all, g = one guess, other key = done):");
            String userAnswer = input.next();
            if (userAnswer.equals("a")) {
                displayGuesses(guesses);
            } else if (userAnswer.equals("g")) {
                lookUpGuess(guesses);
            } else {
                answer = false;
            }

        } while (answer == true);
    }

    /**
     * big method that assemble other method and method playagain.
     *
     * @param the input from user
     */
    public static void playGames(String[] args) {
        int trueAnswer = genAnswer(args);
        int[] guesses = playGame(trueAnswer);
        reviewGuesses(guesses);
        boolean playagain = playAgain();
        if (playagain == true) {
            playGames(args);
        } else {
            System.out.println("Thank you for playing our games. Bye!");
        }
    }
}
