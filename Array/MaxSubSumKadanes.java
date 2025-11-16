// import java.util.*;
// public class MaxSubSumKadanes {

//     public static void kadanes(int numbers[]){
//     int ms = Integer.MIN_VALUE; // ms = Max sum(-infinite)
//     int cs = 0 ;//cs=Current sum

//     for(int i=0; i<numbers.length; i++){
//         cs = cs + numbers[i];
//         if(cs<0) {
//             cs = 0;
//         }
//         ms = Math.max(cs,ms);
//     }
//     System.out.println("our max subarray sum is :" +ms);
// }
// public static void main(String args[]){
//     //int numbers[] = {-2, -3, 4, -1, -2, 1, 5, -3}; ans = 7
//     Scanner sc = new Scanner(System.in);
//     System.out.println("Enter the length of the array :");
//     int length = sc.nextInt();
//     int numbers[] = new int[length];
//     System.out.println("Enter the numbers in array :");
//     for(int i=0; i<numbers.length; i++) {
//         numbers[i] = sc.nextInt();
//     }
//     kadanes(numbers);
//     }   
// }/

public class MaxSubSumKadanes {

    public static void kadanes(int numbers[]){
    int ms = Integer.MIN_VALUE; // ms = Max sum(-infinite)
    int cs = 0 ;//cs=Current sum

    int start =0;
    int ansStart = -1, ansEnd = -1;

    for(int i=0; i<numbers.length; i++){
        if(cs == 0) {
            start = i; //starting index 
        }

        cs = cs + numbers[i];
        if(cs<0) {
            cs = 0;
        }
        //ms = Math.max(cs,ms);

        if(cs > ms) {
            ms = cs;

            ansStart = start;
            ansEnd = i;
        }

    }
    System.out.println("our max subarray sum is :" +ms);

    //printing the subarray:
    System.out.print("The subarray is: [");
    for(int i=ansStart; i<=ansEnd; i++) {
        System.out.print(numbers[i] +" ");
    }
    System.out.print("]n");
}
    public static void main(String args[]){
        int numbers[] = {-2, -3, 4, -1, -2, 1, 5, -3}; //ans = 7
        // int numbers[] = {-1};
   
        kadanes(numbers);
    }   
}
