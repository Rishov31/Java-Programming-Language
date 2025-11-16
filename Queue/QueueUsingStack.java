import java.util.*;

public class QueueUsingStack {
    static class Queue {
        static Stack<Integer> s1 = new Stack<>();//use jcf of stack
        static Stack<Integer> s2 = new Stack<>();

        public static boolean isEmpty() {
            return s1.isEmpty();
        }
        //add ->O(n)
        public static void add(int data) {//O(n)
            while(!s1.isEmpty()) {//jotokhon s1 khali na hochee totokhon s1 er element s2 ta shift korte thabo
                s2.push(s1.pop());
            }
            s1.push(data);

            while(!s2.isEmpty()) {// s2 er sob element s1 e shift
                s1.push(s2.pop()); //s1 me push ,s2 se pop karrehe haan
            }
        }
        //remove -> O(1)
        public static int remove() {//O(1)
            if(isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }
            return s1.pop();
        }
        //peek-> O(1)
        public static int peek() {//O(1)
            if(isEmpty()) {
                System.out.println("Queue Empty");
                return -1;
            }
            return s1.peek();
        }
    }
    public static void main(String[] args) {
        Queue q = new Queue();//'<>' it is not use in queue
        q.add(1);                           
        q.add(2);                           
        q.add(3);

        while(!q.isEmpty()) { //jotokhon na khali hobe
            System.out.println(q.peek());
            q.remove();
        }
    }
}

