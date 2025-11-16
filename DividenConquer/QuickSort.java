//import java.util.*;
public class QuickSort {
    public static void printArr(int arr[]) {
        for(int i=0; i<arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public static void quickSort(int arr[], int si, int ei) {
        if(si >= ei) {
            return;
        }
        // last element-> pivot
        int pIdx = partition(arr, si, ei);//pIdx means pivot index
        quickSort(arr, si, pIdx-1); //left part
        quickSort(arr, pIdx+1, ei); //right part
    }

    public static int partition(int arr[], int si, int ei) {
        int pivot = arr[ei];
        int i = si-1;// to makke place for elements smaller than pivot(i = -1)
        //this is for pivot er theke choto element gulo ke swap kore left e anar jonno
        for(int j=si; j<ei; j++) { // j sobsomoy 0 diye suru nao hote pare tai strating indx likhte hobe
            if(arr[j] <= pivot) {
                i++;
                //Swap
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
        //pivot ke sahi jaigai deoar jonno
        i++;
        //Swap 
        int temp = pivot;
        arr[ei] = arr[i]; //not write pivot = arr[i] bcz pivot is a variable amake too array er index er upor
                        //  change chai jeta variable er change func er oppor reflect kore na                        
        arr[i] = temp;
        return i;                   
    }
    public static void main(String[] args) {
        int arr[] = {6, 3, 9, 8, 2, 5};
        quickSort(arr, 0, arr.length-1);
        printArr(arr);
    }
}
