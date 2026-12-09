package udomsilp.pannatat.lab4;

import java.util.Scanner;

public class NumberGuessingMethodGame {
    public static int add(int a, int b) {
        int sum = a + b;
        return sum;}

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num1 = Integer.parseInt(args[0]);
        int num2 = Integer.parseInt(args[1]);
        
        int result = add(num1,num2);
        System.out.print(result);
    }
}
