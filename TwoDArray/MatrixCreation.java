import java.util.*;
public class MatrixCreation {
    public static void main(String ars[]){
        int matrix[][] = new int[3][3];
        int n = matrix.length, m = matrix[0].length;
        
        //input
        Scanner sc = new Scanner(System.in);
        for(int i=0; i<n; i++) {
            for(int j=0; j<m; j++) {
                matrix[i][j] = sc.nextInt();
                
            }
        }
        //output
        for(int i=0; i<n; i++) {
            for(int j=0; j<m; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}

/* 
//If no fixed size colmn present
        int arr[][] = {
                {1,2,3,4},
                {5,6},
                {7,8,9}
        };
        for(int row = 0; row<arr.length; row++) {
            for(int col = 0; col<arr[row].length; col++) {
                System.out.print(arr[row][col] + " ");
            }
            System.out.println();
        }
    }
}
*/
