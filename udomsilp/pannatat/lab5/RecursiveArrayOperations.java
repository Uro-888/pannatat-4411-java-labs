package udomsilp.pannatat.lab5;

import java.util.Arrays;

/**
 * RecursiveArrayOperations let user input the array and calculate.
 *
 * @author Pannatat Udomsilp
 * @version 1.0
 */

public class RecursiveArrayOperations {
    /**
     * main method that run the program.
     *
     * @param values of the array
     */

    public static void main(String[] args) {
        int[] numbers = { 3, 5, 2, 8, 6, 2, 9 };
        if (args.length > 0) {
            numbers = new int[args.length];
            for (int i = 0; i < args.length; i++) {
                numbers[i] = Integer.parseInt(args[i]);
            }
        }
        int first = numbers[0];
        System.out.println("Array: " + Arrays.toString(numbers));
        System.out.println("Sum: " + calculateSum(numbers, numbers.length));
        System.out.println("Sum of the first 3: " + calculateSum(numbers, 3));
        System.out.println("Maximum: " + findMaximum(numbers, numbers.length));
        System.out.println("Maximum of the first 3: " + findMaximum(numbers, 3));
        System.out.println("Occurrences of 2: " + countOccurrences(numbers, 2, 0));
        System.out.println("Occurrences of " + first + ": " + countOccurrences(numbers, first, 0));
    }

    /**
     * calculate sum of all numbers in the array.
     *
     * @param the array that you want to calculate
     * @param the number of the array length
     * @return sum of the array
     */

    public static int calculateSum(int[] arr, int n) {
        if (n <= 0) {
            return 0;
        }
        return arr[n - 1] + calculateSum(arr, n - 1);
    }

    /**
     * find maximum number in the array.
     *
     * @param values of the array
     * @param number of the array length
     * @return the number of maximum
     */

    public static int findMaximum(int[] arr, int n) {
        if (n == 1) {
            return arr[0];
        }
        return Math.max(arr[n - 1], findMaximum(arr, n - 1));
    }

    /**
     * Counts the number that has same value in the array.
     *
     * @param values   the array to check
     * @param values   the target number
     * @param position in the array
     * @return the count of the number that have same value
     */

    public static int countOccurrences(int[] arr, int target, int index) {
        if (index >= arr.length) {
            return 0;
        }
        int count = 0;
        if (arr[index] == target) {
            count++;
        }
        return count + countOccurrences(arr, target, index + 1);
    }
}
