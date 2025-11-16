import java.util.*;
public class MatrixNumberSearch {
    public static boolean search(int matrix[][], int key) {
        for(int i=0; i<matrix.length; i++) {
            for(int j=0; j<matrix[0].length; j++) {
                if(matrix[i][j] == key) {
                    System.out.println("Found at cell (" + i +","+ j +")");
                    return true;
                }
            }
        }
        System.out.println("key not found");
        return false;
    }
    public static void main(String ars[]){
        int matrix[][] = new int[3][3];
        int n = matrix.length, m = matrix[0].length;
        
        //input
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the elements:");
        for(int i=0; i<n; i++) {
            for(int j=0; j<m; j++) {
                matrix[i][j] = sc.nextInt();
                
            }
        }

        System.out.println("Enter the key :");
        int key = sc.nextInt();
        search(matrix, key);
    }
}

