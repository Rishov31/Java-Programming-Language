public class OptimizedBubbleSort {
    public static void modifiedBubbleSort(int arr[]) {// here check that amra jodi jante pari amader array 
        for(int turn=0; turn<arr.length-1; turn++) {  //already sort hoyegeche so ar sort korar dorkar nei 
            boolean swapped = false;                 //so,we ingore that steps. to amader eta jante hobe je 
            for(int j=0; j<arr.length-1-turn; j++) { // akta particular turn e arr sort ache na nei..seta bujte  
                if (arr[j] > arr[j+1]) {             // gele dekhbo akta itretion er modhye aktao swap hoyeche 
                    //swap                          //naki ,jodi hoy then next step jabo na hole ar next step 
                    int temp = arr[j];              //jabo na
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swapped = true;//swap happened
                }
            }
            if(swapped == false) {// check if swap is not happened
                break;
            }
        }
    }
    public static void printArr(int arr[]) {
        for(int i=0; i<arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String args[]) {
        int arr[] = {5, 4, 1, 3, 2};
        modifiedBubbleSort(arr);
        printArr(arr);
    }
}

