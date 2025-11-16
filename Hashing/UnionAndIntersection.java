import java.util.*;

public class UnionAndIntersection {
    public static void main(String[] args) {
        int arr1[] = {7, 3, 9};
        int arr2[] = {6, 3, 9, 2, 9, 4};
        HashSet<Integer> set = new HashSet<>();

        //Union ->TC = O(m+n)
        for(int i=0; i<arr1.length; i++) {
            set.add(arr1[i]);
        }

        for(int i=0; i<arr2.length; i++) {
            set.add(arr2[i]); //add the element of array2 in the same set jate arr1 bade je unique element gulo thake segulo add hobe in the set
        }

        System.out.println("Union count = " + set.size());
        System.out.print("The elements of unions are :");
        for(int UnionSet : set) {
            System.out.print(UnionSet+" ");
        }
        System.out.println();

        //Intersection ->TC = O(m+n)
        set.clear();
    //for print the elements make a new hashset
        HashSet<Integer> set1 = new HashSet<>();

        for(int i=0; i<arr1.length; i++) {
            set.add(arr1[i]);
        }

        int count = 0;
        for(int i=0; i<arr2.length; i++) {
            if(set.contains(arr2[i])) {
                count++;
                set1.add(arr2[i]); //for print the element
                set.remove(arr2[i]);
            }
        }

        System.out.println("Intersection =" + count);
        System.out.print("The elements of unions are :");
        for(int interSet : set1) {
            System.out.print(interSet+" ");
        }
    } 
}
