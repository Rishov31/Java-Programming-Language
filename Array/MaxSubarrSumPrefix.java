import java.util.*;
public class MaxSubarrSumPrefix {
    public static void maxSubarraySum( int numbers[]) {
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;//-infinity
        int prefix[] = new int[numbers.length];

        prefix[0] = numbers[0];
        //converting prefix array
        for(int i=1; i<prefix.length; i++) {//->Convert into prefix array..starting from i=1
            prefix[i] = prefix[i-1] + numbers[i];
        }
        //calculate subarray sum from prefix array
        for(int i=0; i<numbers.length; i++){//->calculate subarray sum
            int start = i;
            for(int j=i; j<numbers.length; j++) {
                int end = j;
                currSum = start ==0 ? prefix[end] : prefix[end] - prefix[start-1];// if start==0 then only
                                                //prefix[end] add hobe otherwise baki sob case e ':' er pore ja ache hobe 
                if(maxSum < currSum) {
                    maxSum = currSum;
                }
           }
        }
        System.out.println("max Sum =" + maxSum);
    }
    public static void main(String args[]) {
        //int numbers[] = {1, -2, 6, -1, 3}; Ans:8
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of athe array");
        int length = sc.nextInt();
        int numbers[] = new int[length];
        System.out.println("Enter the numbers of array :");
        for(int i=0; i<length; i++) {
            numbers[i] = sc.nextInt();
        }
        maxSubarraySum(numbers);
    }
}
