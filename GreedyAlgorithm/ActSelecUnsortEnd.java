import java.util.*;
public class ActSelecUnsortEnd {
    public static void main(String[] args) { // Time complexity = O(n)
        int start[] = {1, 3, 0, 5, 8, 5};
        int end[] = {2, 4, 6, 7, 9, 9};// ending is sorted 

        //sorting(if end is not sorted)
        int activities[][] = new int[start.length][3];
        for(int i=0; i<start.length; i++) {
            activities[i][0] = i; //ith idx e i store korar kono sence nei abi ke liye; kintu jokhon 2d arr sort hoye jabe, 
            activities[i][1] = start[i];   // tokhon original idx ki kore peta chelega , isiliye original idx peheleyi store kar liya
            activities[i][2] = end[i];
        }
        //sort in 2d array-> LAMDA Fxn->Comparator.comparingDouble(o -> o[2]) ekhane o[2] means colmn no. 2(ending time) er basis e sort korte hobe
        Arrays.sort(activities, Comparator.comparingDouble(o -> o[2]));//-> this line is called Lamda func->shortform of big fxn->o[2]->colm 2 (means ending time) er basis e sorting korte

        //end time basis sorted
        int maxAct = 0;
        ArrayList<Integer> ans = new ArrayList<>();

        //1st activity
        maxAct = 1;
        ans.add(activities[0][0]);
        int lastEnd = activities[0][2];
        for(int i=1; i<end.length; i++) {
            if(activities[i][1] >= lastEnd) {
                //activity select
                maxAct++;
                ans.add(activities[i][0]);
                lastEnd = activities[i][2];
            }
        }

        System.out.println("Max activities =" + maxAct);
        for(int i=0; i<ans.size(); i++){
            System.out.print("A"+ans.get(i)+" ");
        }
        System.out.println();
    }
}
