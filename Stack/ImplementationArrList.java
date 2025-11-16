import java.util.*;
// CODE IS RIGHT RUN AND SEE
public class ImplementationArrList {
    static class Stack {
        static ArrayList<Integer> list = new ArrayList<>();
        public static boolean isEmpty() {
            return list.size() == 0;// if stack is empty return true otherwise false
        }

        //push
        public static void push(int data) {
            list.add(data);
        }

        //pop
        public static int pop() {
            //CORNER CASE
            if(isEmpty()) {
                return -1;
            }
            int top = list.get(list.size() - 1);
            list.remove(list.size()-1); //last idx er value ke remove korbe
            return top;
        }

        //peak -> means jhaak na
        public static int peak() {
            if(isEmpty()) {
                return -1;
            }
            return list.get(list.size() - 1);
        }
    }

    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);

        while(!s.isEmpty()) {// jotokhon isEmpty amader true na diye dei totkhon 
            System.out.println(s.peak());
            s.pop();
        }
    }
}
