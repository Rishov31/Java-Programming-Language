//Question 3 :Write a program to Find Transpose of a Matrix

import java.util.Scanner;

public class Ques3_TransposeOfMatrix {

    public static void printMatrix(int matrix[][]) {
        System.out.println("The matrix is: ");
        for(int i= 0; i < matrix.length;i++) {
            for(int j=0; j<matrix[0].length; j++) {
                System.out.print(matrix[i][j] +" ");
            }
            System.out.println();
        }
    }
    public static void main(String args[]) {
        /*int row = 2, column = 3;
        int matrix[][] = { {2,3,7}, {5,6,7} };
        // Display original matrix
        printMatrix(matrix);
        // Transpose the matrix
        int transpose[][] = new int[column][row];
        for(int i=0; i<row; i++) {
            for(int j=0; j<column; j++) {
                transpose[j][i] =matrix[i][j];
            }
        }*/

         Scanner sc = new Scanner(System.in);
        System.out.println("Enter the numbers of rows :");
        int row = sc.nextInt();
        System.out.println("Enter the numbers of rows :");
        int column = sc.nextInt();
        int matrix[][] = new int[row][column];
        row = matrix.length; 
        column = matrix[0].length;
        System.out.println("Enter the elements :");
        //input
        for(int i=0; i<row; i++) {
            for(int j=0; j<column; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
        // Display original matrix
        printMatrix(matrix);
        // Transpose the matrix
        int transpose[][] = new int[column][row];
        for(int i=0; i<row; i++) {
            for(int j=0; j<column; j++) {
                transpose[j][i] =matrix[i][j];
            }
        }
        // print the transposed matrix
        printMatrix(transpose);
    }
}
