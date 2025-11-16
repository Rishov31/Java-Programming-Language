import java.util.*;

public class MajorityElement { //T.C = O(n)
    public static void main(String[] args) {
        int arr[] = {1, 3, 2, 5, 1, 3, 1, 5, 1};
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<arr.length; i++) {
            // if(map.containsKey(arr[i])) {
            //     map.put(arr[i], map.get(arr[i] + 1));
            // } else {
            //     map.put(arr[i], 1);
            // }

            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1); //map.getOrDefault te key pass kori(ekane arr[i]) tar jonno value peye jai ar jodi sei key ta exist na kore then normal get func null
                                                                           //value return kore but ei function ta akta default value jeta ami nije set korte parbo seta ke pass o korte parbo as a parameter(ekhane default value 0 rakhbo karon 
                                                                           // jodi key exist na kore tahole frequency oi key er 0 thakbe)
        }

        // Set<Integer> keySet = map.keySet(); //ekane ami alada kore amr keyset ke store korechi ->ekhane ami map.KeySet function ke call korechi jeta amake akta set name er data structure debe jar modhye amar key store thakbe.. tar upor ami loop chaliyechi
        // for(Integer key : keySet) {
        //     if(map.get(key) > arr.length/3) {
        //         System.out.println(key);
        //     }
        // }

        //shortcut of this-- don't need to store alada kore
        for(Integer key : map.keySet()) {
            if(map.get(key) > arr.length/3) {
                System.out.println(key);
            }
        }
    }
}
