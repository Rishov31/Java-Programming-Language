import java.util.*;
public class ReverseAnArray {
    public static void reverse(int numbers[]) {
        int first = 0, last = numbers.length-1;

        while(first < last) {// first <= last lekhar proyojon hoy na karon mid ele (6) nejikei swap korle same number thake
            //swap
            int temp = numbers[last];
            numbers[last] = numbers[first];
            numbers[first] = temp;

            first++;
            last--;
        }
    }

    public static void main(String args[]) {
        //int numbers[] = {2, 4, 6, 8, 10};
        
        //take array input
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array :");
        int n = sc.nextInt();
        int numbers[] = new int[n];//creating array
        System.out.println("Enter the elements :");
        for(int i=0; i<n; i++) {
            numbers[i] = sc.nextInt();
        }
        reverse(numbers);
        //Print array
        for(int i=0; i<numbers.length; i++){
            System.out.print( numbers[i]+" ");
        }
        System.out.println();
    }
}
