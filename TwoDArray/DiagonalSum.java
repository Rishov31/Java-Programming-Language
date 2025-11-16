import java.util.Scanner;

public class DiagonalSum {
    public static int diagonalSum(int matrix[][]) {
        int sum = 0;
//BRUTE FORCE : O(n^2)
        // for(int i=0; i<matrix.length; i++) {  
        //     for(int j=0; j<matrix[0].length; j++) {
        //         if(i == j) { // for primary diagonal
        //             sum += matrix[i][j];
        //         }
        //         else if(i+j == matrix.length-1) { //Secondary diagonal  -> If the condition in an if statement evaluates to true, the code within that if block will execute, and the else if or else blocks will be skipped
        //             sum += matrix[i][j];
        //         } 
        //     } 
        // } 

    // OPTIMZED CODE
        for(int i=0; i<matrix.length; i++) {
            //pd
            sum += matrix[i][i];
            //sd
            if(i != matrix.length-1-i) //This is for overlapping condition (mid number is count only once)[i!=j]
                sum+=matrix[i][matrix.length-1-i];
        }
        return sum;
    }
    /*public static void main(String[] args) {
        int matrix[][] = {{1, 2, 3, 4},
                          {5, 6, 7, 8},
                          {9, 10, 11, 12},
                          {13, 14, 15, 16}};
*/
        public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the numbers of rows :");
        int n = sc.nextInt();
        System.out.println("Enter the numbers of cols :");
        int m = sc.nextInt();
        int matrix[][] = new int[n][m];
        m = matrix.length; 
        n = matrix[0].length;
        System.out.println("Enter the elements :");
        //input
        for(int i=0; i<n; i++) {
            for(int j=0; j<m; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
        System.out.print(diagonalSum(matrix));
    }
}
