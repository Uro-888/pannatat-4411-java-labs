package udomsilp.pannatat.lab4;

import java.util.Scanner;

public class MatrixExplorer {
    static int[][] matrix;
    static int numRows;
    static int numCols;
    static Scanner input = new Scanner(System.in);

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

    public static void showMatrix() {
        System.out.println("Matrix:");
        for (int i = 0; i < numRows; i++) {
            for (int count = 0; count < numCols; count++) {
                System.out.print(matrix[i][count] + " ");
            }
            System.out.println();
        }
    }

    public static void showByColumn() {
        System.out.print("By column: ");
        for (int i = 0; i < numCols; i++) {
            for (int count = 0; count < numRows; count++) {
                System.out.print(matrix[count][i] + " ");
            }
        }System.out.println();
    }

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
        }System.out.println();
    }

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
        }System.out.println();
    }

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

    public static void printLabeled(String label, int[] values) {
        System.out.print(label);
        for (int i = 0; i < values.length; i++) {
            System.out.print(values[i] + " ");
        }System.out.println();
    }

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
