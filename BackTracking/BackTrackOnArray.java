public class BackTrackOnArray {
    public static void changeArr(int arr[], int i, int val) {
        // base case
        if(i == arr.length) {
            printArr(arr);
            return;
        }
        //recursion(kaam)
        arr[i] = val;
        changeArr(arr, i+1, val+1); //fnx call step 
        //uporer call theke jokhon bapes aaegii tokhon arr[i] te jei value store chilo tate  -2 korbo
        //THIRD LINE
        arr[i] = arr[i] -2; //backtracking step always after fucntion call
    }

    public static void printArr(int arr[]) {//For print the array
        for(int i=0; i<arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int arr[] = new int[5]; //declare array size
        changeArr(arr, 0, 1); 
        printArr(arr);
    }
}
