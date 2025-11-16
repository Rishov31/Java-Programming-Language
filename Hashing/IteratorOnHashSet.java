import java.util.*;

public class IteratorOnHashSet {
    public static void main(String[] args) {
        HashSet<String> cities = new HashSet<>(); //Unorder o/p
        cities.add("Delhi");
        cities.add("Mumbai");
        cities.add("Noida");
        cities.add("Bengaluru");

        // Iterator it = cities.iterator(); //it ->Inerator type er object
        // while(it.hasNext()) { //hasNext is a function ; 'it' track er age kichu exist kore naki
        //     System.out.println(it.next());
        // }
            //OR
        for(String city : cities) { //proteck cities akta akta kore store hobe city te then print it
            System.out.println(city);
        }
    }
}
