package udomsilp.pannatat.lab4;

import java.util.Scanner;

public class GuessingGamesWithMethods {
    static int min;
    static int max;
    static int maxTries;
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        configure();
        playGames(args);
    }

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

    public static boolean playAgain() {
        System.out.print("Want to play again (Y or y):");
        String playAgain = input.next();
        if (playAgain.equals("y") || playAgain.equals("Y")) {
            return true;
        } else {
            return false;
        }
    }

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
