//Question 1: Given an integer array nums, return true if any value appears at least twice in the array, 
// and return false if every element is distinct.

import java.util.*;

public class Ques1{
   public static boolean containsDuplicate(int arr[],int length) {
        for(int i=0; i<arr.length-1 ; i++) {
             for(int j=i+1; j<arr.length ; j++ ) {
                if( arr[i] == arr[j] ) { 
                    return true ; 
                } 
            } 
        }
        return false; 
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int length=sc.nextInt();
        int arr[]=new int[length];
        for(int i=0;i<length;i++){
            arr[i]=sc.nextInt();
        }

        if(containsDuplicate(arr,length))
        {
            System.out.println("true! it contains duplicate");
        }
        else{
            System.out.println("false! no duplicate present here");
        }
    }
}


// //knowing java Hashset :(OPTIMIZE)
// public boolean containsDuplicate(int[] nums) {
//     HashSet<Integer> set = new HashSet<>(); 
//     for(int i=0; i<nums.length; i++) {
//         if(set.contains(nums[i])) { 
//            return true;
//         } else {
//             set.add(nums[i]);
//             }
//     } 
//     return false;
// }
//     public static void main(String[] args){

// }
// }