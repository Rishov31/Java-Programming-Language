import java.util.*;

public class ActivitySelection { 
    public static void main(String[] args) { // Time complexity = O(n)
        int start[] = {1, 3, 0, 5, 8, 5};
        int end[] = {2, 4, 6, 7, 9, 9};// ending is sorted 
        
        //end time basis sorted
        int maxAct = 0;
        ArrayList<Integer> ans = new ArrayList<>();

        //1st activity always performed
        maxAct = 1;
        ans.add(0);// add first act '0'->mainly A0 likhbo

        int lastEnd = end[0];// end[0] = 2-> jeta first act er end time
        for(int i=1; i<end.length; i++) {
            if(start[i] >= lastEnd) {//Means non-overlapping ->start time>= last choosen activity er end time
                //activity select
                maxAct++;
                ans.add(i);
                lastEnd = end[i];
            }
        }

        System.out.println("Max activities =" + maxAct);

        for(int i=0; i<ans.size(); i++){ //Kon kon activity select korechi 
            System.out.print("A"+ans.get(i)+" ");
        }
        System.out.println();
    }
}
