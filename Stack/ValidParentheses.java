import java.util.*;

public class ValidParentheses {
    public static boolean isValid(String str) {
        Stack<Character> s = new Stack<>();

        for(int i=0; i<str.length(); i++) {
            char ch = str.charAt(i);
            //oening case
            if(ch == '(' || ch == '{' || ch == '[') {
                s.push(ch);
            } else {
                if(s.isEmpty()) { //return false if the string is full of colsing bracket like "))}}]" so ami jodi check kori then satck e kono first bracket e exist kore na means empty
                    return false;
                }
                // check pairing
                if( (s.peek() == '(' && ch == ')') || (s.peek() == '{' && ch == '}') || (s.peek() == '[' && ch == ']') ) {
                    s.pop();
                } else {
                    return false;
                }
            }
        }
        if(s.isEmpty()) {
            return true;
        } else { //jodi extra starting bracket roye jai then --
            return false;
        }
    }
    public static void main(String[] args) {
        String str = "({})[]"; //true
        //String str = "(({}) []"" //false
        System.out.println(isValid(str));
    }
}
