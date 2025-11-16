import java.util.*;
public class ReverseAstring {
    public static String reverseString(String str) {
        Stack<Character> s = new Stack<>();
        int idx = 0;
        while(idx < str.length()) {
            s.push(str.charAt(idx));
            idx++;
        }
        StringBuilder result = new StringBuilder("");
        while(!s.isEmpty()){ //stack theke char ke berkorbo ar StringBuilder e diye debo jotokhon stack khali na hobe
            char curr = s.pop();
            result.append(curr);
        }
        return result.toString(); //String builder ar String er type alada alada hoy, tai strBuilder er value ke string e 
    }                             // store korate .toString use hoy
    public static void main(String[] args) {
        String str = "abc";
        String result = reverseString(str);
        System.out.println(result);
    }
}
