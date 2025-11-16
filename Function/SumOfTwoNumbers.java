import java.util.*;
public class SumOfTwoNumbers {
    public static void calculatesum(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Value of a:");
        int a = sc.nextInt();
        System.out.print("Value of b:");
        int b = sc.nextInt();
        int sum = a+b;
        System.out.print("Sum is:" + sum);
    }

    public static void main(String args[]){
        calculatesum();
    }
}
