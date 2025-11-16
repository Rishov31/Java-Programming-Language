//Question: Use the following sorting algorithms to sort an array in DESCENDING order :
//a.Bubble Sort
//b.Selection Sort
//c.Insertion Sort
//d.Counting Sort
//You can use this array as an example :[3,6,2,1,8,7,4,5,3,1]

public class Ques_1 {
    public static void bubbleSort(int arr[]) {
        for(int tern=0; tern<arr.length-1; tern++) {
            for(int j=0; j<arr.length-1-tern; j++) {
                if(arr[j]<arr[j+1]){
                    //swap
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp; 
                }
            }
        }
    }

    public static void selectionSort(int arr[]) {
        for(int i=0; i<arr.length-1; i++) {
            int minPos = i;
            for(int j=i+1; j<arr.length; j++) {
                if(arr[minPos] < arr[j]) {
                    minPos = j;
                }
            }
            //swap
            int temp = arr[minPos];
            arr[minPos] = arr[i];
            arr[i] = temp;
        }
    }

    public static void insertionSort(int arr[]) {
        for(int i=1; i<arr.length; i++) {
            int curr = arr[i];
            int prev = i-1;
        //finding the correct pos to insert
        //Sorting in decending order
            while(prev >=0 && arr[prev] < curr) {
                arr[prev+1] = arr[prev];//prev ke prev er agla wala element e push korte hobe
                prev--;
            }
            //insertion
            arr[prev+1] = curr;
        }
    }

    public static void countingSort(int arr[]) {
        int largest = Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++) {
            largest = Math.max(largest, arr[i]);
        }

        int count[] = new int[largest+1];
        for(int i=0; i<arr.length; i++) {//Here I count freq so I iterate original arr
            count[arr[i]]++;
        }

        //sorting
        int j=0;
        for(int i=0; i<count.length; i++) { // Here I sort so iterate in freq arr
            while(count[i] < 0) {
                arr[j] = i;
                j++;
                count[i]--;
            }
        }
    }
    

    // public static void reverseArr(int arr[]) {
    //     int first = 0; int last = arr.length-1;
    //     while(first<last) {
    //         //swap
    //         int temp = arr[first];
    //         arr[first] = arr[last];
    //         arr[last] = temp; 
    //         first++;
    //         last--;
    //     }
    // }
    public static void printArr(int arr[]) {
        for(int i=0; i<arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int arr[] = {3,6,2,1,8,7,4,5,3,1};

        bubbleSort(arr);
        // reverseArr(arr);
        printArr(arr);

        selectionSort(arr);
        //reverseArr(arr);
        printArr(arr);

        insertionSort(arr);
        printArr(arr);

        countingSort(arr);
        //reverseArr(arr);
        printArr(arr);
    }
}
