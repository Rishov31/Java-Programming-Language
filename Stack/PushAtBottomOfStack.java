import java.util.*;

public class PushAtBottomOfStack {
    public static void pushAtBottom(Stack<Integer> s, int data) {
        if(s.isEmpty()) {
            s.push(data);
            return;
        }
        int top = s.pop();
        pushAtBottom(s, data); //apply recursion
        s.push(top);
    }
    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();//This is by java collection framework(it is use for making a full stack without help arrlist ar LL)
        s.push(1);
        s.push(2);
        s.push(3);

        pushAtBottom(s, 4);
        while(!s.isEmpty()) {
            System.out.println(s.pop());
        }
    }
}