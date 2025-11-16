//BinarySearch in an unsorted array
import java.util.*;

public class bstpractice {
    public static int binSearch(int arr[],int key) {
        int start=0, end=arr.length-1;
        while(start<=end) {
            int mid = (start+end)/2;

            if(arr[mid] == key) {
                return mid;
            }
            if(arr[mid]<key){
                start = mid+1;
            }
            else {
                end = mid-1;
            }
        }
        return -1;
    }

    public static void bubbleSort(int arr[],int key) {
        for(int turn=0; turn<arr.length-1; turn++ ) {
            boolean swapped = false;
            for(int j=0; j<arr.length-1; j++) {
                if(arr[j] > arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] =temp;
                    swapped = true;
                }
            }
            if(swapped == false) {
                break;
            }
        }
        System.out.println("The key "+key+"is at"+binSearch(arr,key));
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int length = sc.nextInt();
        int arr[] = new int[length];
        System.out.println("Enter the numbers: ");
        for(int i=0; i<length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the key :");
        int key = sc.nextInt();
        bubbleSort(arr, key);
    }
}
