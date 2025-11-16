import java.util.*;
public class PairPrinting {
    public static void printPairs(int numbers[]) {
        int tp = 0; // tp=total pair

        for(int i=0; i<numbers.length; i++) {
            int curr = numbers[i]; //Current value= 2 -> 3 ->4 -> ...
            for(int j=i+1; j<numbers.length; j++) {
                System.out.print("(" + curr + "," + numbers[j] + ")");
                tp++;
            } 
            System.out.println();
        }
        System.out.println("total pairs =" + tp);
    }    

    public static void main(String args[]) {
        //int numbers[] = {2, 4, 6, 8, 10};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int length=sc.nextInt();
        int numbers[]=new int[length];
        System.out.println("Enter the array numbers :");
        for(int i=0;i<length;i++){
            numbers[i]=sc.nextInt();
        }
        printPairs(numbers);
    }
}
