import java.util.*;
public class LLpractice {
    public static class Node{
        int data;
        Node next;

        public Node(int data){//constructor
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int size;

    public void addFirst(int data) {
        Node newNode = new Node(data);
        size++;
        if(head == null) {
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    public void addLast(int data){
        Node newNode = new Node(data);
        size++;
        if(head==null) {
            head = tail=newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }

    public void add(int data,int indx) {
        Node newNode = new Node(data);
        size++;
        if(indx==0) {
            addFirst(data);
            return;
        }
        Node temp = head;
        int i=0;
        while(i<indx-1) {
            temp = temp.next;
            i++;
        }
        newNode.next = temp.next;
        temp.next = newNode;

    }
    public void print() {
        if(head==null) {
            System.out.println("LL is empty");
            return;
        }
        Node temp = head;
        while(temp != null) {
            System.out.print(temp.data+"->");
            temp = temp.next;
        }
        System.out.println("null");;
    }

    public int removeFirst() {
        if(size == 0) {
            System.out.println("LL is empty");
            return Integer.MIN_VALUE;
        }else if(size == 1) { //Here head = tail
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        int val = head.data;
        head = head.next;
        size--;
        return val;
    }

    public int removeLast() {
        if(size == 0) {
            System.out.println("LL is empty");
            return Integer.MIN_VALUE;
        }else if(size == 1) { //Here head = tail
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        Node prev = head;
        for(int i=0; i<size-2; i++) {
            prev = prev.next;
        }
        int val = prev.next.data;
        prev.next = null;
        tail=prev;
        size--;
        return val;
    }

    public int itrSearch(int key){
        Node temp = head;
        int i=0;
        while(temp!=null) {
            if(temp.data==key)
                return i;
            temp=temp.next;
            i++; 
        }
        return -1;
        
    }
    public int recSearch(int key) {
        return helper(head, key);
    }
    public int helper(Node head, int key) {
        if(head == null) {
            return -1;
        }
        if(head.data == key) {
            return 0;
        }
        int idx = helper(head.next,key);
        if(idx == -1) {
            return -1;
        }
        return idx+1;
    }

    public void reverse() {
        Node prev = null;
        Node curr = tail = head;
        Node next;
        while(curr!=null){
            next= curr.next;
            curr.next = prev;
            prev =curr;
            curr = next;
        }
        head = prev ;
    }

    public void removeNthnode(int n) {
        //calculate size
        Node temp = head;
        int size = 0;
        while(temp != null) {
            temp = temp.next;
            size++;
        }
        if(n == size){
            head = head.next;
            return;
        }
        Node prev = head;
        for(int i=0; i<size-n-1; i++){
            prev = prev.next;
        }
        prev.next = prev.next.next;
        return;
    }

    public Node findMid(Node head) {

        Node fast = head;
        Node slow = head;
        while(fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    public boolean checkPalindrome() {
        if(head==null || head.next == null) {
            return true;
        }
        Node midNode = findMid(head);
        //reverse the 2nd part
        Node prev = null;
        Node curr = midNode;
        Node next;
        while(curr!=null){
            next= curr.next;
            curr.next = prev;
            prev =curr;
            curr = next;
        }
        Node right = prev ;
        Node left = head;

        while(right != null) {
            if(left.data != right.data) {
                return false;
            }
            left = left.next;
            right= right.next;
        }
        return true;
    }

    public static void main(String[] args) {
        LLpractice ll = new LLpractice();
        ll.addFirst(1);
        ll.addFirst(2);
        ll.addFirst(2);
        ll.addFirst(1);
        // ll.addLast(5);
        // ll.add(6,3);
        ll.print();
        // ll.removeFirst();
        // ll.print();
        // ll.removeLast();
        // ll.print();

        // System.out.println(ll.itrSearch(2));
        // System.out.println(ll.recSearch(3));

        // ll.reverse();
        // ll.print();
        //System.out.println(ll.size); 
        
        // ll.removeNthnode(3);
        // ll.print();

        System.out.println(ll.checkPalindrome());

    }
}

