import java.util.*;

public class ReverseAstack {    // Using recursion we can reverse the stack into the same stack.. 

    public static void pushAtBottom(Stack<Integer> s, int data) {
        if(s.isEmpty()) {
            s.push(data);
            return;
        }
        int top = s.pop();
        pushAtBottom(s, data);
        s.push(top);
    }

    public static void reverseStack(Stack<Integer> s) {
        if(s.isEmpty()) {
            return;
        }
        int top = s.pop(); //upor theke pop korte thekbo
        reverseStack(s);
        pushAtBottom(s, top);//here top=1 bcz prev to prev line I store the top(last element 1)
    }

    public static void printStack(Stack<Integer> s) {
            while(!s.isEmpty()) {
                System.out.println(s.pop());
            }
    }
    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        
        //3, 2, 1
        reverseStack(s);
        printStack(s);
        //1, 2, 3
    }
}
