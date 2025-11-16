import java.util.*;

public class NonRepeatingLetter {
    public static void printNonRepeater(String str) {
        int freq[] = new int[26]; //'a'-'z'
        Queue<Character> q = new LinkedList<>();

        for(int i=0; i<str.length(); i++) {
            char ch = str.charAt(i);
            q.add(ch);
            freq[ch-'a']++;
            //check is my front non-repeating letter exist kore 
            while(!q.isEmpty() && freq[q.peek()-'a'] > 1) {//Queue ke front me check karna hai ki non-repeating element exist karte hai
                q.remove();                     //ki nehi...if non-repeating then print
            }
            //ebar duto case hote pare 1. queue empty 2.queue er front e non-repeating letter ache which i have to peek
            if(q.isEmpty()) {
                System.out.print(-1+" ");
            } else {
                System.out.print(q.peek()+" ");
            }
        }
        System.out.println();
    }
    public static void main(String args[]) {
        String str = "aabccxb";
        printNonRepeater(str);
    }
}
