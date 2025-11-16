//import java.util.*;
//import java.util.LinkedList;

public class Basic {
    //Create a single node for single object 
    public static class Node {
        int data;
        Node next;

        public Node(int data) {//constructor
            this.data = data;
            this.next = null;
        }
    }
    //head and tail are only one in a LL so we can define it akta property er moto which is pressent in Node class
    public static Node head;
    public static Node tail;
    public static int size;
    public void addFirst(int data) {
        
        //Step1 = creat new Node
        Node newNode = new Node(data);
        size++;
        if(head == null) { // Node khali hole
            head = tail = newNode;
            return;
        }
         //Step2 - newNode next = head
        newNode.next = head; // link

        //step3 - head = newNode
        head = newNode;
    }

    public void addLast(int data) {
        Node newNode = new Node(data);
        size++;
        if(head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }

    public static void main(String[] args) {
        //For create LL
        Basic ll = new Basic(); // same class(ekhane 'Basic') er akta object baniyechi 'll' name er - ar ei 'll'
                                //object er modhyei ami sob node create korbo

        //methods 
        ll.addFirst(2);
        ll.addFirst(1);
        ll.addLast(3);
        ll.addLast(4);
        System.out.println(ll.size);
    }
}
