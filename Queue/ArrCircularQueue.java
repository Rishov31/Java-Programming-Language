import java.util.*;
public class ArrCircularQueue {
    static class Queue {
        static int arr[]; //for storing the array make it static
        static int size;
        static int rear;
        static int front;

        Queue(int n) {
            arr = new int[n]; 
            size = n;
            rear = -1;
            front = -1;
        }

        public static boolean isEmpty() {
            return rear == -1 && front == -1; // queue is empty
        }

        public static boolean isFull() {
            return (rear+1) % size == front;   //circular queue means array te jokhon dekhbo element bhorte bhorte 
        }                                 //jokhon raer last index e chole jabe then jokhon e rear next index e jete chiabe means (rear+1) % size = 0 dekhbe front bose ache tokhon bujbo array full hoye geche

        //add
        public static void add(int data) {
            if(isFull()) { // queue is full
                System.out.println("Queue is full");
                return ;
            }
            //when we add 1st element
            if(front == -1) {
                front = 0;
            }
            rear = (rear + 1) % size;  //update rear by one..
            arr[rear] = data;
        }

        //remove
        public static int remove() {
            if(isEmpty()) {
                System.out.println("Empty queue");
                return -1;
            }

            int result = arr[front];
            
            if(rear == front) {//last ele delete
                rear = front = -1;
            } else { //otherwise front ke delete korbo and update front by one..
                front = (front + 1)%size;
            }
            return result;
        }

        //peek
        public static int peek() {
            if(isEmpty()) {
                System.out.println("Empty queue");
                return -1;
            }
            return arr[front];
        }
    }
    public static void main(String args[]) {
        Queue q = new Queue(3);
        q.add(1);
        q.add(2);
        q.add(3);
        System.out.println(q.remove());
        q.add(4);
        System.out.println(q.remove());
        q.add(5);
        while(!q.isEmpty()) { //jotokhon na khali hobe
            System.out.println(q.peek());
            q.remove();
        }
    }
}


