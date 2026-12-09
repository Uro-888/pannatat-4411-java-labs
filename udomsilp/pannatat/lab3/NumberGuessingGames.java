/**
 * NumberGuessingGames lets the user play a number guessing game again if the player type y or Y
 * then the user can choose the max,min number and guessround then play.
 *
 * Author: Pannatat Udomsilp
 * ID: 693040441-1
 * Sec: 2
 * Last updated: 2026-12-09
 */
package udomsilp.pannatat.lab3;

import java.util.Scanner;

public class NumberGuessingGames {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String playagain = "y";
        do {int i = 0;
            if (args.length == 0) {
                System.out.print("Enter the min value:");
                int min = input.nextInt();
                int max;
                int max_tries;
                int guess;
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
                    guess = input.nextInt();
                    if (guess == answer) {
                        System.out.println("Congratulations!");
                        if (i == 1) {
                            System.out.println("You have tried " + i + " time");
                        } else {
                            System.out.println("You have tried " + i + " times");
                        }
                        break;
                    } else if (guess < answer && guess <= max && guess >= min) {
                        System.out.println("Try a higher number!");
                    } else if (guess > answer && guess <= max && guess >= min) {
                        System.out.println("Try a lower number!");
                    } else if (guess > max) {
                        System.out.println("The number must be between " + min + " and " + max);
                        i--;
                    } else if (guess < min) {
                        System.out.println("The number must be between " + min + " and " + max);
                        i--;
                    }
                } while (i < max_tries);
                if (guess != answer && i >= max_tries) {
                    System.out.println("You have tried " + i + " times. " + "You ran out of guesses" + "\n"
                            + "The answer is " + answer);
                }
                System.out.print("Want to play again ");
                playagain = input.next();
            } else if (args.length == 1) {
                int number = Integer.parseInt(args[0]);
                int min;
                int max;
                int max_tries;
                int guess;
                do {
                    System.out.print("Enter the min value:");
                    min = input.nextInt();
                    if (min > number) {
                        System.out.println("The min value must be at least equal to the number you fill in");
                    }
                } while (min > number);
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
                    System.out.print("Enter an integer between " + min + " and " + max + ":");
                    guess = input.nextInt();
                    if (guess == number) {
                        System.out.println("Congratulations!");
                        if (i == 1) {
                            System.out.println("You have tried " + i + " time");
                        } else {
                            System.out.println("You have tried " + i + " times");
                        }
                        break;
                    } else if (guess < number && guess <= max && guess >= min) {
                        System.out.println("Try a higher number!");
                    } else if (guess > number && guess <= max && guess >= min) {
                        System.out.println("Try a lower number!");
                    } else if (guess > max) {
                        System.out.println("The number must be between " + min + " and " + max);
                        i--;
                    } else if (guess < min) {
                        System.out.println("The number must be between " + min + " and " + max);
                        i--;
                    }
                } while (i < max_tries);
                if (guess != number && i >= max_tries) {
                    System.out.println("You have tried " + i + " times. " + "You ran out of guesses" + "\n"
                            + "The answer is " + number);
                }
                System.out.print("Want to play again ");
                playagain = input.next();
            } else {
                System.err.println("Error.");
                System.exit(1);
            }
        } while (playagain.equals("y") || playagain.equals("Y"));
        System.out.println("Thank you for playing our games. Bye! and end the program.");
        input.close();
    }

}
