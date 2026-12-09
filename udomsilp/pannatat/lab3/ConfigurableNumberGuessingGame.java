/**
 * ConfigurableNumberGuessingGame let the user choose the min,max and guessround
 * of the game then guess.
 *
 * Author: Pannatat Udomsilp
 * ID: 693040441-1
 * Sec: 2
 * Last updated: 2026-12-09
 */
package udomsilp.pannatat.lab3;

import java.util.Scanner;

public class ConfigurableNumberGuessingGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int i = 0;
        if (args.length == 0) {
            System.out.print("Enter the min value:");
            int min = input.nextInt();
            int max;
            int max_tries;
            do {
                System.out.print("Enter the max value:");
                max = input.nextInt();
                if (max < min) {
                    System.out.println("The max value must be at least equal to the min value.");
                }
            } while (max < min);
            do {
                System.out.print("Enter the maximum number of tries:");
                max_tries = input.nextInt();
                if (max_tries <= 0) {
                    System.out.println("The maximum number of tries must be greater than 0");
                }
            } while (max_tries <= 0);
            System.out.println("Welcome to a number guessing game!");
            int answer = min + (int) (Math.random() * (max - min + 1));
            do {
                i++;
                System.out.print("Enter an integer between " + min + " and " + max + ":");
                int guess = input.nextInt();
                if (guess == answer) {
                    System.out.println("Congratulations!");
                    if (i == 1) {
                        System.out.println("You have tried " + i + " time.");
                    } else {
                        System.out.println("You have tried " + i + " times.");
                    }
                    System.exit(0);
                } else if (guess < answer) {
                    System.out.println("Try a higher number!");
                } else if (guess > answer) {
                    System.out.println("Try a lower number!");
                }
            } while (i < max_tries);
            System.out.println(
                    "You have tried " + i + " times." + "\n" + "You ran out of guesses." + "The answer is " + answer);
        } else if (args.length == 1) {
            int number = Integer.parseInt(args[0]);
            int min;
            int max;
            int max_tries;
            do {
                System.out.print("Enter the min value:");
                min = input.nextInt();
                if (min < number) {
                    System.out.println("The min value must be at least equal to the number you fill in");
                }
            } while (min < number);
            do {
                System.out.print("Enter the max value:");
                max = input.nextInt();
                if (max < min) {
                    System.out.println("The max value must be at least equal to the min value.");
                }
            } while (max < min);
            do {
                System.out.print("Enter the maximum number of tries:");
                max_tries = input.nextInt();
                if (max_tries <= 0) {
                    System.out.println("The maximum number of tries must be greater than 0");
                }
            } while (max_tries <= 0);
            System.out.println("Welcome to a number guessing game!");
            do {
                i++;
                System.out.print("Enter an integer between 1 and 20:");
                int guess = input.nextInt();
                if (guess == number) {
                    System.out.println("Congratulations!");
                    if (i == 1) {
                        System.out.println("You have tried " + i + " time.");
                    } else {
                        System.out.println("You have tried " + i + " times.");
                    }
                    System.exit(0);
                } else if (guess < number) {
                    System.out.println("Try a higher number!");
                } else if (guess > number) {
                    System.out.println("Try a lower number!");
                }
            } while (i < max_tries);
            System.out.println(
                    "You have tried " + i + " times." + "\n" + "You ran out of guesses." + "The answer is " + number);
        } else {
            System.err.println("Error.");
        }
        input.close();
    }
}
