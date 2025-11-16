public class NQueens {
//CODE IS RIGHT BUT SOME ERROR SHOW IN OUTPUT PLEASE CHECK AND FIX IT
    public static boolean isSafe(char board[][], int row, int col) {
        
        //check safty in vertical up
        for(int i=row-1; i>=0; i--) {
            if(board[i][col] == 'Q') {//upore Q bose ache mane unsafe so
                return false;
            }
        }
        //diag left up
        for(int i=row-1, j=col-1; i>=0 && j>=0; i--,j--) {
            if(board[i][j] == 'Q') {
                return false;
            }
        }
        //diag right up
        for(int i=row-1, j=col+1; i>=0 && j<board.length; i--,j++) {
            if(board[i][j] == 'Q') {
                return false;
            }
        }
        return true;
    }
    public static void nQueens(char board[][], int row) {// For one solution ques void should be boolean type
        //base case
        if(row == board.length) {
            printBoard(board); //print the board for see the combination of Queens
            //For count the number of ways we comment out the prev code line means we can't print board and write-
            count++;
            System.out.println("Total ways to solve n queens =" + count);
            return;
        }
        //column loop
        for(int j=0; j<board.length; j++) {// ak ak column e giye Queen bosabo
            if(isSafe(board, row, j)) { //For check the sitting posn of Q is safe or not
                board[row][j] = 'Q';
                nQueens(board, row+1); // recursively call for next row
                // backtrack kore abar queen ke same row te onno ghore bosate hole oi row theke ager ta urate hobe so
                board[row][j] = '.';//bactracking step.
            }
        }
    }

    //function for printing board
    public static void printBoard(char board[][]) {
        System.out.println("------ chess board -----");
        for(int i=0; i<board.length; i++) {
            for(int j=0; j<board.length; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    //for count number of ways 
    static int count = 0;
    public static void main(String args[]) {
        int n=4;
        char board[][] = new char[n][n];
        //initialize
        for(int i=0; i<n; i++) {
            for(int j=0; j<n; j++) {
                board[i][j] = '.'; // using '.' means oi jaiga ta ekhon khali keo bose ni
            }
        }

        nQueens(board, 0); // 0 row theke bosano suru korechi
        //for print count
        
    }
}
