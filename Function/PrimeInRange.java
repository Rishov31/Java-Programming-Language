public class PrimeInRange {    

    //public class PrimeNumberOrNot {
    public static boolean isPrime(int n) {
        for(int i=2; i<=n-1; i++) {
            if(n%i == 0) { //completely divided
                return false;
            }
        }
        return true;
    }

    public static void primesInRange(int n) { //void karon ami kichu return korchi na only number print korchi
        for(int i=2; i<=n; i++) {
            if(isPrime(i)) { // true
                System.out.print(i+" ");
            }
        }
        System.out.println();
    }

    public static void main(String args[]){
        primesInRange(20);
    }
}
