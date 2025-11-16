//Question2 : Write a method named isEven that accepts an int argument.
//The method should return true if the argument is even, or false otherwise. Also write a 
//program to test your method.

import java.util.*;
public class Ques2 {
    public static boolean isEven(int n) {
        //boolean isEven = true;
        if(n%2 != 0) {
            return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number:");
        int n = sc.nextInt();
        isEven(n);
        if(isEven(n)){//True
            System.out.println("Number is Even");
        }
        else {
            System.out.println("Number is odd");
        }
    }
}