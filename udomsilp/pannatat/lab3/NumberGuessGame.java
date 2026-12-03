package udomsilp.pannatat.lab3;
import java.util.Scanner;
    public class NumberGuessGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final int MIN = 1;
        final int MAX = 20;
        final int MAX_TRIES = 5;
        int i = 0;
        if (args.length ==0) {
            System.out.println("Welcome to a number guessing game!");
            int answer = MIN + (int) (Math.random() * (MAX - MIN + 1));
            do {
                i++;
                System.out.print("Enter an integer between 1 and 20:");
                int guess = input.nextInt();
                if (guess == answer) {
                    System.out.println("Congratulations!"); 
                    if (i == 1) {
                        System.out.println("You have tried " + i + " time.");
                    }else {
                        System.out.println("You have tried " + i + " times.");
                    }
                System.exit(0);}
                else if (guess < answer) {
                    System.out.println("Try a higher number!");
                }else if (guess > answer) {
                    System.out.println("Try a lower number!");
                }
            }
            while (i < MAX_TRIES);
            System.out.println("You have tried " + i + " times." + "\n" + "You ran out of guesses." + "The answer is " + answer);
        }
        else if (args.length == 1) {
            int number = Integer.parseInt(args[0]);
            System.out.println("Welcome to a number guessing game!");
            do {
                i++;
                System.out.print("Enter an integer between 1 and 20:");
                int guess = input.nextInt();
                if (guess == number) {
                    System.out.println("Congratulations!");
                    if (i == 1) {
                        System.out.println("You have tried " + i + " time.");
                    }else {
                        System.out.println("You have tried " + i + " times.");
                    }
                    System.exit(0);}
                else if (guess < number) {
                    System.out.println("Try a higher number!");
                }else if (guess > number) {
                    System.out.println("Try a lower number!");
                }
            }
            while (i < MAX_TRIES);
            System.out.println("You have tried " + i + " times." + "\n" + "You ran out of guesses." + "The answer is " + number);
        }else {
            System.err.println("Error.");
        }
        input.close();
    }
    
}
