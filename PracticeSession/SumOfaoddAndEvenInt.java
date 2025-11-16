// Write a program that reads a set of integers, and then prints the sum of the even and odd integers
//1.50.30 time lecture
import java.util.*;
public class SumOfaoddAndEvenInt {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int odd_sum = 0;
        int even_sum = 0;
        int choice = 0;

        do {//we ensureing in do-while loop that loop is exicuting atleast one time
            System.out.print("Enter the number of input :");
            int n = sc.nextInt();// one input(i/p 1)

            if(n%2 == 0) {
                even_sum += n;
            } else {
                odd_sum += n;
            }
            System.out.print("Do you want to continue? Press 1 for yes or 0 for no");
            choice = sc.nextInt();//another input(i/p 2)
        } while(choice==1);//while(i/p 2 ==1)

        System.out.println("Sum of even number: "+even_sum);
        System.out.println("Sum of odd number: "+odd_sum);
    }
}
