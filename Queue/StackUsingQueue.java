import java.util.*;

public class StackUsingQueue {
    /*
    static class Stack {
        static Queue<Integer> q1 = new LinkedList<>();// use jcf of queue
        static Queue<Integer> q2 = new LinkedList<>();

        public static boolean isEmpty() {
            return q1.isEmpty() && q2.isEmpty();//ete dutokei check korte hobe karon we don't know that which queue have element
        }

        //add function
        public static void push(int data) {
            if(!q1.isEmpty()) {//jo bhi queue non-empty hobe tatei element add kore debo
                q1.add(data);
            } else {
                q2.add(data);
            }
        }

        public static int pop() {
            if(isEmpty()) {
                System.out.println("Empty stack");
                return -1;
            }
            int top = -1;
            // q1 e element store thakle case 1..abar q2 te store thakle case2
            //case 1
            if(!q1.isEmpty()) {
                while(!q1.isEmpty()) {// jotokhon q1 na empty hoy
                    top = q1.remove();//top e last element store kore niyechi ..loop jokhone break hobe last top ke print kore debo
                    if(q1.isEmpty()) {// khali hoye gele loop se braek-> agar q1 empty ho jayega too top ke andar last ele store ache(prev line)
                        break;//break kortei line 46. return top; 
                    }
                    q2.add(top);//jodi q1 e last ele na thake
                }
            } else { //case 2
                while(!q2.isEmpty()) {
                    top = q2.remove();
                    if(q2.isEmpty()) {
                        break;
                    }
                    q1.add(top);
                }
            }
            return top;
        }
        public static int peek() {
            if(isEmpty()) {
                System.out.println("Empty stack");
                return -1;
            }
            int top = -1;
            //case 1
            if(!q1.isEmpty()) {
                while(!q1.isEmpty()) {
                    top = q1.remove();              
                    q2.add(top);
                }
            } else { //case 2
                while(!q2.isEmpty()) {
                    top = q2.remove();
                    q1.add(top);
                }
            }
            return top;
        }
    }
    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);

        while(!s.isEmpty()) { //jotokhon na khali hobe
            System.out.println(s.peek());
            s.pop();
        }
    }*/


    public static class Stack {
        private Queue<Integer> q = new LinkedList<>();

        public void push(int x) {
            q.add(x);
            for (int i = 1; i < q.size(); i++) {
                q.add(q.remove());
            }
        }

        public int pop() {
            return q.remove();
        }

        public int top() {
            return q.peek();
        }

        public boolean empty() {
            return q.isEmpty();
        }
    }

    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);

        while(!s.empty()) { //jotokhon na khali hobe
            System.out.println(s.top());
            s.pop();
        }
    }
}

