public class ImplementLL {
    //Initialization of node
    static class Node {
        int data;
        Node next;

        Node(int data) { //constructor
            this.data = data;
            this.next = null;
        }
    }
    static class Queue {
        static Node head = null;
        static Node tail = null;

        public static boolean isEmpty() {
            return head == null && tail == null; // queue is empty
        }
        // we not write yhe isFull condn bcz LL is dynamic

        //add
        public static void add(int data) {
            Node newNode = new Node(data);
            if(head == null) { //1st time element add 
                head = tail = newNode;
                return;
            }
            // jodi erokom na hoy means LL already ele exist kore then
            tail.next = newNode;
            tail = newNode;
        }

        //remove
        public static int remove() {
            if(isEmpty()) {
                System.out.println("Empty queue");
                return -1;
            }

            int front = head.data;
            //single ele in LL
            if(tail == head) {
                tail = head = null;
            } else {
                head = head.next; // head apne app gayeb ho jaye ga
            }
            return front;
        }

        //peek
        public static int peek() {
            if(isEmpty()) {
                System.out.println("Empty queue");
                return -1;
            }
            return head.data;
        }
    }
    public static void main(String args[]) {
        Queue q = new Queue();// Don't assign size bcz this is LL
        q.add(1);
        q.add(2);
        q.add(3);

        while(!q.isEmpty()) { //jotokhon na khali hobe
            System.out.println(q.peek());
            q.remove();
        }
    }
}

