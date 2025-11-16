// public class Factorial {
//     public static int factorial(int n){
//         int f = 1;
//         for(int i=1; i<=n; i++){
//             f = f*i;
//         }
//         return f;
//     }
//     public static void main(String args[]){
//         //int n=5;
//         //int f = factorial(5);
//         //System.out.println("n! = " +f);
//         System.out.println(factorial(5));
//     }
// }

//By recursion
public class Factorial {
    public static int factorial(int n){
        if(n==0 || n==1)
        {
            return 1;
        }
        else
        {
            return n * factorial(n-1);
        }
        
    }
    public static void main(String args[]){
        System.out.println(factorial(5));
    }
}