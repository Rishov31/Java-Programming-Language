public class RemoveDuplicate {
    public static void removeDuplicates(String str, int idx, StringBuilder newStr, boolean map[]) {
        if(idx == str.length()) { // reaching upto str.length means last.
            System.out.println(newStr);
            return;
        }

        //kaam
        char currChar = str.charAt(idx); 
        if(map[currChar-'a'] == true) {
            //Then this is duplicate then call next string char 
            removeDuplicates(str, idx+1, newStr, map);
        } else { // if false(means map er modhye curr character aseini ekhono)
            map[currChar-'a'] = true;
            removeDuplicates(str, idx+1, newStr.append(currChar), map);
        }
    }
    public static void main(String[] args) {
        String str = "appnnacollege";
        removeDuplicates(str, 0, new StringBuilder(""), new boolean[26]);
    }
}
