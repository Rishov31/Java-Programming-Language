import java.util.*;

public class InbuiltSort {

    public static void printArr(int arr[]) {
        for(int i=0; i<arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String args[]) {
        int arr[] = {5, 4, 1, 3, 2};
        //Inbuilt Sort function
        Arrays.sort(arr);
        printArr(arr);
        //If I want to sort idx 0 to 3 ..
        // Arrays.sort(arr, 0, 3);
        // printArr(arr); -> Output = 1 4 5 3 2
    }
}
