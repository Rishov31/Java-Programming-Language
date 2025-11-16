import java.util.*;

public class ValidAnagram { //T.C -> O(n) -> n is no. of char
    public static boolean isAnangram(String s, String t) {
        if(s.length() != t.length()) {
            return false;
        }
        HashMap<Character, Integer> map = new HashMap<>();

        for(int i=0; i<s.length(); i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1); //map.getOrDefault(ch, 0) + 1 ->if number not exist then it's become 0 and if exist then +1 
        }

        for(int i=0; i<t.length(); i++) {
            char ch = t.charAt(i);
            if(map.get(ch) != null) { //means already exist is map
                if(map.get(ch) == 1) { //if value 1 then map theke seta ke totally delete kore debo..not need to do first e 0 korbo then delete korbo...1 thakle akdom direct delete kore debo
                    map.remove(ch);
                } else { //otherwise 1 er theke besi thakle -1 korbo
                    map.put(ch, map.get(ch) - 1);
                }
            } else { 
                return false;//means t er modhye emon kono character ache jeta map e ba 's' e exist kore na 
            }
        }

        return map.isEmpty(); //jodi map.isEmpty true return kore then return true if return false then false(means 's' er modhye ekhono kono character exist kore jeta ekhono map e ache)
    }
    public static void main(String[] args) {
        String s = "tulip";
        String t = "lipid";

        System.out.println(isAnangram(s, t));
    }
}
