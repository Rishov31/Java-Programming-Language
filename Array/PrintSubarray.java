import java.util.*;
public class PrintSubarray {
    public static void printSubarray( int numbers[]) {
        int ts=0; // ts= total subarray
        int sum = 0;
        int maxSum = 0;
        for(int i=0; i<numbers.length; i++) {
            int start = i;
            for(int j=i; j<numbers.length; j++) {
                int end = j;
                for(int k=start; k<=end; k++) { // print all the element between start and end
                    sum += numbers[k];
                    System.out.print("["+numbers[k]+"]");
                }
                // System.out.println("= "+ sum);
                ts++;
                if(maxSum < sum) {
                    maxSum = sum;
                }
                System.out.println();
           }
           System.out.println("= "+ sum);
           System.out.println();
        }
        System.out.println("Total subarray =" + ts);
        System.out.println("Maximum sum of subarrays =" + maxSum);
    }
    public static void main(String args[]) {
        //int numbers[] = {2, 4, 6, 8, 10};
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array :");
        int length = sc.nextInt();
        int numbers[] = new int[length];//create the array 
        System.out.println("Enter the array numbers :");
        for(int i=0; i<length; i++) {//input the numbers in array
            numbers[i] = sc.nextInt();
        }
        printSubarray(numbers);
    }
}