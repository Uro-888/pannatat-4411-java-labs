package udomsilp.pannatat.lab4;

import java.util.Scanner;

/**
 * MatrixExplorer let user input the number and build the matrix.
 *
 * @author Pannatat Udomsilp
 * @version 1.0
 */
public class MatrixExplorer {
    static int[][] matrix;
    static int numRows;
    static int numCols;
    static Scanner input = new Scanner(System.in);

    /**
     * main method that run the program.
     *
     * @param input from user
     */
    public static void main(String[] args) {
        inputMatrix();
        showMatrix();
        showByColumn();
        showSnake();
        showMainDiagonal();
        printLabeled("Row sums: ", computeRowSums());
        printLabeled("Column sums: ", computeColumnSums());
        showTransposed();
    }

    /**
     * let the user set the row and colums.
     *
     * @return the matrix that user build
     */
    public static int[][] inputMatrix() {
        System.out.print("Enter the number of rows:");
        numRows = input.nextInt();
        System.out.print("Enter the number of columns:");
        numCols = input.nextInt();
        if (numRows < 1 || numCols < 1) {
            System.err.println("Error: The number of rows and columns must be positive");
            System.exit(1);
        }
        matrix = new int[numRows][numCols];
        for (int i = 0; i < numRows; i++) {
            System.out.print("Enter row " + (i + 1) + ": ");
            for (int count = 0; count < numCols; count++) {
                int num = input.nextInt();
                matrix[i][count] = num;
            }
        }
        return matrix;

    }

    /**
     * show the matrix that the user build.
     *
     */
    public static void showMatrix() {
        System.out.println("Matrix:");
        for (int i = 0; i < numRows; i++) {
            for (int count = 0; count < numCols; count++) {
                System.out.print(matrix[i][count] + " ");
            }
            System.out.println();
        }
    }

    /**
     * show the matrix the counting a colums frist.
     *
     */
    public static void showByColumn() {
        System.out.print("By column: ");
        for (int i = 0; i < numCols; i++) {
            for (int count = 0; count < numRows; count++) {
                System.out.print(matrix[count][i] + " ");
            }
        }
        System.out.println();
    }

    /**
     * show the matrix by counting zigzag.
     *
     */
    public static void showSnake() {
        System.out.print("Snake: ");
        boolean swap = true;
        for (int i = 0; i < numRows; i++) {
            if (swap == true) {
                for (int count = 0; count < numCols; count++) {
                    System.out.print(matrix[i][count] + " ");
                }
                swap = false;
                continue;
            }
            if (swap == false) {
                for (int count = numCols - 1; count >= 0; count--) {
                    System.out.print(matrix[i][count] + " ");
                }
                swap = true;
                continue;
            }
        }
        System.out.println();
    }

    /**
     * show the matrix diagonal.
     *
     */
    public static void showMainDiagonal() {
        System.out.print("Main diagonal: ");
        if (numRows <= numCols) {
            for (int i = 0; i < numRows; i++) {
                System.out.print(matrix[i][i] + " ");
            }
        }
        if (numRows > numCols) {
            for (int i = 0; i < numCols; i++) {
                System.out.print(matrix[i][i] + " ");
            }
        }
        System.out.println();
    }

    /**
     * calculate sum of each rows.
     *
     * @return array of sums
     */
    public static int[] computeRowSums() {
        int[] sum = new int[numRows];
        for (int i = 0; i < numRows; i++) {
            int total = 0;
            for (int count = 0; count < numCols; count++) {
                total += matrix[i][count];
            }
            sum[i] = total;
        }
        return sum;
    }

    /**
     * calculate sum of each columns.
     *
     * @return array of sums
     */
    public static int[] computeColumnSums() {
        int[] sum = new int[numCols];
        for (int i = 0; i < numCols; i++) {
            int total = 0;
            for (int count = 0; count < numRows; count++) {
                total += matrix[count][i];
            }
            sum[i] = total;
        }
        return sum;
    }

    /**
     * print label and array.
     *
     * @param label
     * @param array
     */
    public static void printLabeled(String label, int[] values) {
        System.out.print(label);
        for (int i = 0; i < values.length; i++) {
            System.out.print(values[i] + " ");
        }
        System.out.println();
    }

    /**
     * show array that already transposed.
     *
     */
    public static void showTransposed() {
        System.out.println("Transposed:");
        for (int i = 0; i < numCols; i++) {
            for (int count = 0; count < numRows; count++) {
                System.out.print(matrix[count][i] + " ");
            }
            System.out.println();
        }
    }
}
