public class Introduction {
    public static int fib(int n, int f[]) { //O(n)
        if(n == 0 || n ==1) {
            return n;
        }
        if(f[n] != 0) { //if fib[n] 0 noi mane fib(n) is already calculated
            return f[n];
        }
        // if not calculated then calculate it and store in array
        f[n] = fib(n-1, f) + fib(n-2, f);
        return f[n]; 
    }

//By tabulation method---
    public static int fibTabulation(int n) { //O(n)
        int dp[] = new int[n+1];
        dp[0] = 0;
        dp[1] = 1;
        for(int i=2; i<=n; i++) {
            dp[i] = dp[i-1] + dp[i-2];
        }

        return dp[n]; //ans
    }
    public static void main(String args[]) {
        int n = 5;
        int f[] = new int[n+1];//f[] is a integer array where I store all fibonacci(We use n+1 size bcz fib has '0')
        //initially f[] array te all are '0'->bcz not initialize by any value
        //System.out.println(fib(n, f));
        System.out.println(fibTabulation(n));
    }
}
