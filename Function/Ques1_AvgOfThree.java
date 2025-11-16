// //Write a Java method to compute the averageof three numbers.

// public class Ques1_AvgOfThree {
//     public static void avgOfThreeNum(int a,int b,int c){
//         int avg = (a+b+c)/3;
//         System.out.println("Avg is"+ avg);
//     }
//     public static void main(String[] args) {
//         int a=3;
//         int b=4;
//         int c=5;
//         avgOfThreeNum(a,b,c);
//     }
// }


//Solution
import java.util.*;
public class Ques1_AvgOfThree{
    public static void main(String[]args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Input the first number: ");
        double x=sc.nextDouble();
        System.out.print("Input the second number:");
        double y=sc.nextDouble();
        System.out.print("Input the third number: ");
        double z=sc.nextDouble();
        System.out.print("The average value is "+ average(x,y,z)+"\n");
    }
public static double average(double x,double y,double z) {
    return(x+y+z) /3;}
}