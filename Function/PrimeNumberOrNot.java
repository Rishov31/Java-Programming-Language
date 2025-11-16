// public class PrimeNumberOrNot {
//     public static boolean isPrime(int n) {
//         boolean isPrime = true; // initialise that number is prime.
//         for(int i=2; i<=n-1; i++) {
//             if(n%i == 0) { // completely divided
//                 isPrime = false;
//                 break;
//             }
//         }
//         return isPrime;
//     }
//     public static void main(String args[]){
//         System.out.println(isPrime(5));
//     }
// }


// without extra variable:
// public class PrimeNumberOrNot {
//     public static boolean isPrime(int n) {
//         for(int i=2; i<=n-1; i++) {
//             if(n%i == 0) { // completely divided
//                 return false;
//             }
//         }
//         return true;
//     }
//     public static void main(String args[]){
//         System.out.println(isPrime(5));
//     }
// }

// OPTIMIZED WAY
public class PrimeNumberOrNot {
    public static boolean isPrime(int n) {
        if(n == 2) {
            return true;
        }
        for(int i=2; i<=Math.sqrt(n); i++) {
            if(n%i == 0) { // completely divided
                return false;
            }
        }
        return true;
    }
    public static void main(String args[]){
        System.out.println(isPrime(7));
    }
}
