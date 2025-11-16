import java.util.*;

public class CreationOfTwoDArr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows :");
        int n = sc.nextInt();
        System.out.print("Enter the number of columns :");
        int m = sc.nextInt();
        int matrix[][] = new int[n][m];
        //int matrix[][] = new int[3][3];
        //int n = matrix.length, m=matrix[0].length;
        n = matrix.length; m=matrix[0].length;

        System.out.println("Enter the elements :");
        //Scanner sc = new Scanner(System.in);
        for(int i=0; i<n; i++) {
            for(int j=0; j<m; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        //output
        System.out.println("The matrix is :");
        for(int i=0; i<n; i++) {
            for(int j=0; j<m; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }   
    }
}
