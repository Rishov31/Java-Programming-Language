//import java.util.*;

public class AddInMiddle {
    //Creat a single node for single object 
    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;

    public void addFirst(int data) {

        //Step1 = creat new Node
        Node newNode = new Node(data);
        if(head == null) {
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
        if(head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }
    public void print() {
        if(head == null) {
            System.out.println("LL is empty");
            return;
        }
        Node temp = head;
        while(temp != null) {
            System.out.print(temp.data+"->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    //For add in middle(at any index)
    public void add(int idx, int data) {//here idx mane ami kon index e newNode ke add korte chai
        if(idx == 0) {// here I try to insert as head
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        Node temp = head;
        int i = 0;
        //Searching where the newNode is placed
        while(i < idx-1) {
            temp = temp.next;
            i++;
        }
        //i = idx-1; temp -> prev
        newNode.next = temp.next;
        temp.next = newNode;
    }

    public static void main(String args[]) {
        AddInMiddle ll = new AddInMiddle();
        ll.addFirst(2);
        ll.addFirst(1);
        ll.addLast(3);
        ll.addLast(4);
        ll.add(2, 9); //add in the middle
        ll.print();  
    }
}
