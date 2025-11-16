import java.util.*;

public class FractionalKnapsack {
    public static void main(String[] args) {
        int val[] = {60, 100, 120};
        int weight[] = {10, 20, 30};
        int w = 50;
        /*int val[] = {25, 24 , 15};
        int weight[] = {18, 15, 10}; 
        int w = 20; // ans : 31.5*/

        //sort the ratio -> 'double' variable nebo for fraction 
        double ratio[][] = new double[val.length][2];
        // 0th col => idx store korbo; bcz sort karte time yaad rehegi original idx keya tha
        // 1st col => ratio

        for(int i=0; i<val.length; i++) {
            ratio[i][0] = i;
            ratio[i][1] = val[i]/(double)weight[i]; // akta ke typecast kore dilam jate sob value double e hoy
        }
        // Ascending order ratio sort 
        Arrays.sort(ratio, Comparator.comparingDouble(o -> o[1]));// sort basis of 1 st column -> ratio , jar ratio kom se first e asbe jar besi se pore

        int capacity = w;
        float finalval = 0;
        //but we need descensing sort so iterate a loop in reverse order 
        for(int i=ratio.length-1; i>=0; i--) {
            int idx = (int)ratio[i][0];
            if(capacity >= weight[idx]) { // iclude full item
            finalval += val[idx];
            capacity -= weight[idx];
            } else {
                //include fractional item
                finalval += (ratio[i][1] * capacity);
                capacity = 0;
                break;
            }
        } 
        System.out.println("Final value =" + finalval);
    }
}



//Do this problem With ArrayList
/*
class Solution {
    double fractionalKnapsack(List<Integer> val, List<Integer> wt, int capacity) {
    
        List<double[]> items = new ArrayList<>();  //Creates a list items to store item details. Each item is represented as a double[] array with three elements:
                                                    //val[i] → Item value.   weight[i] → Item weight.  val[i] / (double) weight[i] → Value-to-weight ratio (important for sorting).
        
        for (int i = 0; i < val.size(); i++) {
            items.add(new double[]{val.get(i), wt.get(i), val.get(i) / (double) wt.get(i)});
        }
        
        items.sort((a, b) -> Double.compare(b[2], a[2])); //Sorts the list items in descending order based on the value-to-weight ratio. Double.compare(b[2], a[2]) ensures that items with a higher value-to-weight ratio come first.
        
        double finalValue = 0;
        
        for (double[] item : items) { //Iterates over the sorted items list.
            if (capacity >= item[1]) { //item[1] -> wt of item 
                finalValue += item[0]; // item[0] -> val of item
                capacity -= item[1];
            } else {
                finalValue += (item[2] * capacity);
                break;
            }
        }
        
        return finalValue;
    }
}
 */