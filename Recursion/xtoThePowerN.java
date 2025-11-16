// public class xtoThePowerN {
//     public static int power(int x, int n) {
//         if(n == 0) {
//             return 1;
//         }
//         // int xnm1 = power(x, n-1);
//         // int xn = x * xnm1;
//         // return xn;

//         // Write in a single line:
//         return x * power(x, n-1);
//     }

//     public static void main(String args[]) {
//         System.out.println(power(2, 10));
//     }
// }


// OPTIMIZE TARIKA
public class xtoThePowerN {
    public static int optimizedPower(int a, int n) {
        if(n == 0) {
            return 1;
        }
        int halfPowerSq = optimizedPower(a, n/2) * optimizedPower(a, n/2);// Here call inner function two times so time is more taken

        //For more optimized ->TC=O(logn/2)
          //int halfPower = optimizedPower(a, n/2);
          //int halfPowerSq = halfPower * halfPower;

        //n is odd
        if(n % 2 != 0) {
            halfPowerSq = a * halfPowerSq;
        }
        return halfPowerSq;
    }

    public static void main(String args[]) {
        int a = 2;
        int n = 5;
        System.out.println(optimizedPower(a, n));
    }
}