import java.util.Scanner;

public class SpiralMatrix {
    public static void printSpiral(int matrix[][]) {
        int startRow = 0;
        int startCol = 0;
        int endRow = matrix.length-1;
        int endCol = matrix[0].length-1;

        while(startRow <= endRow && startCol <= endCol) {

            //top boundary // j-> when colomn is used 
            for(int j=startCol; j<=endCol; j++) {
                System.out.print(matrix[startRow][j] +" " ); // strating row fixed
            }

            //right // i->When row is used
            for(int i=startRow+1; i<=endRow; i++){ // starting row too print hoye geche tai startRow+1 theke jabo
                System.out.print(matrix[i][endCol] +" "); // ending column fixed
            }

            //bottom
            for(int j=endCol-1; j>=startCol; j--) {
                if(startRow == endRow) { // majhe akta element jokhon beche jabe tokhon seta print korar jonno
                    break;//break likhlam jata jeta bottom e print hoye jabe seta abar jeno top er jonno print na hoye jai
                }
                System.out.print(matrix[endRow][j]+" "); // ending column fixed
            }

            //left
            for(int i=endRow-1; i>=startRow+1; i--) {
                if(startCol == endCol) {
                    break;//break likhlam jata jeta left e print hoye jabe seta abar jeno right er jonno print na hoye jai
                }
                System.out.print(matrix[i][startCol]+" ");
            }

            startCol++;
            startRow++;
            endCol--;
            endRow--;
        }
    }

    /*public static void main(String args[]) {
        int matrix[][] = {{1, 2, 3, 4},
                          {5, 6, 7, 8},
                          {9, 10, 11, 12},
                          {13, 14, 15, 16}};
        printSpiral(matrix) ;
    } */
      public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the numbers of rows :");
        int n = sc.nextInt();
        System.out.println("Enter the numbers of columns :");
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

        //function call
        printSpiral(matrix);
      }
}
