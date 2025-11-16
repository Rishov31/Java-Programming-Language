public class BubbleSort {
/*
    public static void bubbleSort(int arr[]) {
        for(int turn=0; turn<arr.length-1; turn++) { //Same as turn<=arr.length-2 ->here'<='
            for(int j=0; j<arr.length-1-turn; j++) {
                if (arr[j] > arr[j+1]) {
                    //swap
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }
*/
    //optimized --
    public static void bubbleSort(int arr[]) {
        for(int turn=0; turn<arr.length-1; turn++) { //Same as turn<=arr.length-2 ->here'<='
            int didSwap = 0;
            for(int j=0; j<arr.length-1-turn; j++) {
                if (arr[j] > arr[j+1]) {
                    //swap
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    didSwap = 1;
                }
            }
            if (didSwap == 0) {
                break;
            }
        }
    }
    public static void printArr(int arr[]) {
        System.out.print("After bubble sort :");
        for(int i=0; i<arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String args[]) {
        int arr[] = {5, 4, 1, 3, 2};
        System.out.print("The array is :");
        for(int i=0; i<arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        bubbleSort(arr);
        printArr(arr);
    }
}
