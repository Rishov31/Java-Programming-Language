import java.util.*;

public class IterationOnHashMaps {
    public static void main(String[] args) {
        HashMap<String, Integer> hm = new HashMap<>();
        hm.put("India", 100);
        hm.put("China", 150);
        hm.put("US", 50);
        hm.put("Indonesia", 6);
        hm.put("Nepal", 5);

        //Iterative
        Set<String> keys = hm.keySet(); //remember keySet er 's' ta capital
        System.out.println(keys);
        //Now ei key er upor iteration (means loop) lagabo
        for(String k : keys) { //for each loop ->keys theke akta akta key berobe ar k te store hoye jabe
            System.out.println("Key="+k+ ",value="+hm.get(k));
        }
    }
}
