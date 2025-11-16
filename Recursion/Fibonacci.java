//Print Nth fibonacci number

// public class Fibonacci {
//     public static int fib(int n) {
//         if(n == 0 || n == 1) {
//             return n;
//         }
//         int fnm1 = fib(n-1);
//         int fnm2 = fib(n-2);
//         int fn = fnm1 + fnm2;
//         return fn;
//     }

//     public static void main(String args[]) {
//         int n = 5; // 0+1+1+2+3
//         System.out.println(fib(n));
//     }
// }

// print fibonacci series

public class Fibonacci {
  public static int fib(int n) {
    if(n == 0 || n == 1) {
        return n;
    }
    int fnm1 = fib(n-1);
    int fnm2 = fib(n-2);
    int fn = fnm1 + fnm2;
    return fn;
  }

  public static void main(String args[]) {
    int n = 9;

    System.out.print("Fibonacci Series of " + n + " numbers is: \n");

    for (int i = 0; i < n; i++) {
      System.out.print(fib(i) + " ");
    }
  }
}
