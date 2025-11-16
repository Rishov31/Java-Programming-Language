public class NumberOfWaysNMGrid {
    public static int gridWays(int i, int j, int n, int m) { //i,j is our current cell
        //base case
        if(i == n-1 && j == m-1) { //codition for last cell
            return 1;
        } else if(i == n || j == n) { //Grid theke biyre gele recursion stop korbo
            return 0; // 0 ways 
        }
        int w1 = gridWays(i+1, j, n, m);
        int w2 = gridWays(i, j+1, n, m);
        return w1+w2;
    }
    public static void main(String[] args) {
        int n=3, m=3; //n->row, m->column
        System.out.println(gridWays(0, 0, n, m));
    }
}
