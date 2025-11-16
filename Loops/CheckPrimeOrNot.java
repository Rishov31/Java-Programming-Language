import java.util.*;
public class CheckPrimeOrNot {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number :");
        int n = sc.nextInt();

        if(n==2) {
            System.out.println("n is prime");
        } else{
            boolean isPrime = true;// initialize.
            for(int i=2; i<=n-1;i++){
                if(n%i == 0){ // n is a multiple of i(i not equal to 1 or n)
                    isPrime = false;
                }
            }

            if(isPrime == true) {
                System.out.println("n is Prime");
            } else {
                System.out.println("n is not Prime");
            }
        }
    }
}
