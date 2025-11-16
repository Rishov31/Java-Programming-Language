public class InsertionSort {
    public static void insertionSort(int arr[]) {
        for(int i=1; i<arr.length; i++) {
            int curr = arr[i];
            int prev = i-1;
            //finding the correct pos to insert
            while(prev >=0 && arr[prev] > curr) {//jotokhon prev element current element er cheye boro thakbe totokhon take pichone push korte hobe
                arr[prev+1] = arr[prev];//prev ke prev er agla wala element e push korte hobe
                prev--;
            }

        //Sorting in decending order
            // while(prev >=0 && arr[prev] < curr) {
            //     arr[prev+1] = arr[prev];//prev ke prev er agla wala element e push korte hobe
            //     prev--;
            // }
            //insertion
            arr[prev+1] = curr;//jokhon correct position pabo tokhon dekhbo amar prev correct position theke ak ghor age khiske geche
        }
    }

    public static void printArr(int arr[]) {
        for(int i=0; i<arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int arr[] = {5, 4, 1, 3, 2};
        insertionSort(arr);
        printArr(arr);
    }
}