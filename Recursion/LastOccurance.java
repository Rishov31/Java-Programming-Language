public class LastOccurance {
    public static int lastOccurance(int arr[], int key, int i) {
        if(i == arr.length) {
            return -1;
        }
        int isFound = lastOccurance(arr, key, i+1);//check baki array ta jodi tarpor key peye jai then return isfound
        if(isFound == -1 && arr[i] == key) {
            return i;
        }
        return isFound;
    }
    public static void main(String args[]) {
        int arr[] = {8, 3, 6, 9, 5, 10, 2, 5, 3};
        System.out.println(lastOccurance(arr, 5, 0));
    }
}
