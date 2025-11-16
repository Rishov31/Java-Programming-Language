import java.util.*;

public class HashMapOperation {
    public static void main(String[] args) {
        //create
        HashMap<String, Integer> hm = new HashMap<>();

        //Inserting - O(1)
        hm.put("India", 100);
        hm.put("China", 150);
        hm.put("US", 50);

        System.out.println(hm);  //Hashmap e randomly data Store hoy(It is unordered store)

        //Get - O(1)
        int population = hm.get("India");
        System.out.println(population);
        System.out.println(hm.get("Indonesia"));// -> Null output bcz this is not exist

        //ContainsKey - O(1)
        System.out.println(hm.containsKey("India")); //True means present in HashMap
        System.out.println(hm.containsKey("Indonesia")); //False ->not present

        //remove - O(1)
        System.out.println(hm.remove("China")); //it's remove key and it's value and return it's value and if key is not exist then return null
        System.out.println(hm);

        //Size
        System.out.println(hm.size());

        //Is Empty
        System.out.println(hm.isEmpty()); //False
        hm.clear();
        System.out.println(hm.isEmpty());//true

    }
}
