import java.util.*;

public class FindItineraryForTickets { //T.C =O(n)
    public static String getStart(HashMap<String, String> tickets) {
        HashMap<String, String> revMap = new HashMap<>();

        for(String key : tickets.keySet()) { //tickets hashmap e je je element gulo key te store kore protteck key ar tar value ke revMap e value ke key hisebe ar key ke value hisebe store korbo
            revMap.put(tickets.get(key), key);   //means 'from' ta 'to' hoye jabe ar 'to' ta 'from' hoye jabe
        }

        for(String key : tickets.keySet()) { //tickets er protteck key er jonno loop cholbe it is exist in the key of revMap or not 
            if(!revMap.containsKey(key)) { //if not exist means return false then return that key(that is my starting point)
                return key; // starting point
            }
        }

        return null; //if no starting point exist(this is for remove the syntax error-> emni te erokom kokhono asbe na)
    }
    public static void main(String[] args) {
        HashMap<String, String> tickets = new HashMap<>();
        tickets.put("Chennai", "Bengaluru");
        tickets.put("Mumbai", "Delhi");
        tickets.put("Goa", "Chennai");
        tickets.put("Delhi", "Goa");

        String start = getStart(tickets);
        System.out.print(start);
        for(String key : tickets.keySet()) {
            System.out.print(" -> " + tickets.get(start));
            start = tickets.get(start);
        }

        System.out.println();
    }
}
