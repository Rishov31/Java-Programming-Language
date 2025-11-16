import java.util.*;

public class ClimbStairsMemoization {
    //Memoization - O(n) | by recursion O(2^n)
    public static int countWays(int n, int ways[]) {
        if(n == 0) {
            return 1;
        }
        if(n < 0) {
            return 0;
        }

        if(ways[n] != -1) { //already calculated
            return ways[n];
        }
        ways[n] = countWays(n-1, ways) + countWays(n-2, ways);
        return ways[n];
    }
    public static void main(String[] args) {
        int n=5;
        int ways[] = new int[n+1];
        Arrays.fill(ways, -1);//eta pure array te initially -1 store kore debe(but bydefault kichu na korle array te 0 0 0 0 store thakto)
        System.out.println(countWays(n, ways));
    }
}
    

