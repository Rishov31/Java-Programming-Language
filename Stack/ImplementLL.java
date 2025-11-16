//import java.util.*;

public class ImplementLL {
    static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null; 
        }
    }
    static class Stack {
        static Node head = null;

        public static boolean isEmpty() {
            return head == null;
        }
        //push
        public static void push(int data) {
            Node newNode = new Node(data);

            if(isEmpty()) {
                head = newNode;
                return;
            }
            newNode.next = head;
            head = newNode;
        }

        //pop
        public static int pop() {
            //CORNER CASE
            if(isEmpty()) {
                return -1;
            }
            int top = head.data;
            head = head.next;//-> 2
            return top;//3
        }

        //peak
        public static int peak() {
            if(isEmpty()) {
                return -1;
            }
            return head.data;
        }
    }

    public static void main(String[] args) {
        Stack s = new Stack();
        //Stack<Integer> s = new Stack<>(); // This is 'Stack using java collection frameWork'
        s.push(1);
        s.push(2);
        s.push(3);

        while(!s.isEmpty()) {// jotokhon isEmpty amader true na diye dei totkhon 
            System.out.println(s.peak());
            s.pop();
        }
    }
}

