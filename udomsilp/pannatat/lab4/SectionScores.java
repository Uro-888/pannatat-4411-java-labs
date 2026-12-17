package udomsilp.pannatat.lab4;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

/**
 * SectionScore let the user build matrix that have row as a section and column
 * as a scores.
 *
 * @author Pannatat Udomsilp
 * @version 1.0
 */

public class SectionScores {
    static Scanner input = new Scanner(System.in);
    static int numSecs;

    public static void main(String[] args) {
        int[][] scores = readScores();
        printReport(scores);
    }

    /**
     * read the data if something error or not and let the user input scores.
     *
     * @return the matrix of sectionscore
     */
    public static int[][] readScores() {
        System.out.print("Enter the number of sections: ");
        numSecs = input.nextInt();
        if (numSecs < 1) {
            System.err.println("Error: The number of sections must be positive");
            System.exit(1);
        }
        int[][] matrix = new int[numSecs][];
        for (int i = 1; i <= numSecs; i++) {
            System.out.print("Enter the number of students in section " + i + ": ");
            int numStudents = input.nextInt();
            if (numStudents < 1) {
                System.err.println("Error: The number of students must be positive");
                System.exit(1);
            }
            matrix[i - 1] = new int[numStudents];
            System.out.print("Enter the scores for section " + i + ": ");
            for (int count = 0; count < numStudents; count++) {
                int scores = input.nextInt();
                matrix[i - 1][count] = scores;
            }

        }
        return matrix;
    }

    /**
     * calculate average of each section.
     *
     * @param array of scores of each section
     * @return the average
     */
    public static double calculateAverage(int[] sectionScores) {
        double sum = 0;
        for (int i = 0; i < sectionScores.length; i++) {
            sum += sectionScores[i];
        }
        double average = sum / sectionScores.length;
        return average;
    }

    /**
     * show the average and highest score.
     *
     * @param values the array of scores
     */
    public static void printReport(int[][] scores) {
        for (int i = 1; i <= numSecs; i++) {
            System.out.print("Section " + i + ": ");
            for (int j = 0; j < scores[i - 1].length; j++) {
                System.out.print(scores[i - 1][j] + " ");
            }
            double average = calculateAverage(scores[i - 1]);
            BigDecimal deciAverage = BigDecimal.valueOf(average).setScale(2, RoundingMode.HALF_UP);
            System.out.print(" (average " + deciAverage + ")");
            System.out.println();
        }
        for (int i = 0; i < numSecs; i++) {
            int lastIndex = scores[i].length - 1;
            for (int lastplace = lastIndex; lastplace >= 1; lastplace--) {
                int maxLoc = 0;
                for (int j = 1; j <= lastplace; j++) {
                    if (scores[i][j] > scores[i][maxLoc])
                        maxLoc = j;
                }
                int tmp = scores[i][lastplace];
                scores[i][lastplace] = scores[i][maxLoc];
                scores[i][maxLoc] = tmp;
            }
        }
        int highestScore = 0;
        int highestSection = 0;

        for (int i = 0; i < numSecs; i++) {
            int lastIndex = scores[i].length - 1;
            for (int lastplace = lastIndex; lastplace >= 1; lastplace--) {
                int maxLoc = 0;
                for (int j = 1; j <= lastplace; j++) {
                    if (scores[i][j] > scores[i][maxLoc])
                        maxLoc = j;
                }
                int tmp = scores[i][lastplace];
                scores[i][lastplace] = scores[i][maxLoc];
                scores[i][maxLoc] = tmp;
            }

            if (i == 0 || scores[i][lastIndex] > highestScore) {
                highestScore = scores[i][lastIndex];
                highestSection = i + 1;
            }
        }

        System.out.println("Highest score: " + highestScore + " (section " + highestSection + ")");
    }
}
