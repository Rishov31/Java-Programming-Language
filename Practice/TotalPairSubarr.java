public class TotalPairSubarr {
    public static void totalPairs(int arr[]) {
        int curr = 0;
        int tp=0;
        for(int i=0; i<arr.length; i++) {
            curr = arr[i];
            for(int j=i+1; j<arr.length; j++) {
                System.out.print("("+curr+","+arr[j]+")");
                tp++;
            }
            System.out.println();
        }
        System.out.println(tp);
    }

    public static void printSubarr(int arr[]) {
        int start = 0;
        int end = 0;
        for(int i=0; i<arr.length; i++){
            start =i;
            for(int j=i; j<arr.length; j++) {
                end = j;
                for(int k=start; k<=end; k++) {
                    System.out.print("["+arr[k]+"]");
                }
                System.out.println();
            }
            System.out.println();
        }
        System.out.println();
    }
    public static void main(String[] args) {
        //int arr[] = {2,4,6,8,10};
        //totalPairs(arr);
        //printSubarr(arr);
        
    }
}
