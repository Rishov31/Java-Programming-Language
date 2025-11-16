//import java.util.*;
public class AllCodeLL { 
    public static class Node {
        int data;
        Node next;

        public Node(int data) {//constructor
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int size;

    public void addFirst(int data) { 
        //Step1 = creat new Node
        Node newNode = new Node(data);
        size++;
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
        size++;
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

    public void add(int idx, int data) { //add in the middle
        if(idx == 0) {
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        size++;
        Node temp = head;
        int i = 0;

        while(i < idx-1) {
            temp = temp.next;
            i++;
        }
        //i = idx-1; temp -> prev
        newNode.next = temp.next;
        temp.next = newNode;
    }
    
    public int removeFirst() {
        if(size == 0) {//two special case.... when size=0 & size=1
            System.out.println("LL is empty");
            return Integer.MIN_VALUE;
        } else if(size == 1) { //Here head = tail
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        int val = head.data;
        head = head.next;
        size--;
        return val;//Remove by garbage collector
    }

    public int removeLast() {
        if(size == 0) {
            System.out.println("LL is empty");
            return Integer.MIN_VALUE;
        } else if(size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        // Prev : i = size-2
        Node prev = head;
        for(int i=0; i<size-2; i++) {//Last node er previous node e pouchanor jonno
            prev = prev.next;
        }

        int val = prev.next.data; // tail.data
        prev.next = null;
        tail = prev;
        size--;
        return val;//delete - remove by garbage collector
    }
    
// Iterative Search
    public int itrSearch(int key) {
        Node temp = head;
        int i= 0;

        while(temp != null) {
            if(temp.data == key) { // key found
                return i;
            }
            temp = temp.next;
            i++;
        }
        //key not found
        return -1;
    }
//BY RECURSION SEARCH

    public int recSearch(int key) {//O(n)
        return helper(head, key);
    }
    public int helper(Node head, int key) {// make a helper func bcz recursive call e sudhu ami key pass korachii but amar too bar bar head change hochee
        if(head == null) {//base case-> when head is going to the last position(null)
            return -1;
        }

        if(head.data == key) {
            return 0;//when head ar key same hoye jabe means it is in idx=0 so we write return 0;
        }
        int idx = helper(head.next, key);
        if(idx == -1) { //jodi helper func idx khuje na pai
            return -1;
        }

        return idx+1;// jodi khuje peye jai
    }

//REVERSE a LINKEDLIST: *** Very Imp
    //yaad karne ka tarike -> 3 variable , 4 steps //O(n)
    public void reverse() {
        Node prev = null; //head er pehele bale node null hoy
        Node curr = tail = head;//Java te right to left value assign hoy means head er value tail e assign hobe then tail er value curr e assign hobe
        Node next; // next ke loop e initialize korte hobe

        while(curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr; //purono ta hoye jabe ekhon
            curr = next; //ekhon ta hoye jabe pore
        }
        head = prev;//here curr = null hoye geche so curr er pehele wala node mera head node ho geya so head becomes my prev
    }

    // REMOVE NTH NODE FROM END: *** Very Imp
    public void deleteNthfromEnd(int n) {
        //calculate size
        int sz = 0; //sz = size
        Node temp = head; 
        while(temp != null) {// this loop can calculate my size
            temp = temp.next;
            sz++;
        }
        if(n == sz) {//jodi size 5 hoy ar last theke 5th node LL er head e hobe so head kei delete korte hobe
            head = head.next; //removeFirst operation
            return;
        }
        //(sz-n)idx (node to delete er ager node) e pouchanor jonno
        int i = 1;
        int iToFind = size-n;
        Node prev = head;
        while(i < iToFind) {
            prev = prev.next;
            i++;
        }

        prev.next = prev.next.next;
        return;
    } 
//CHECK IF LL IS PALINDROME - O(n)
//Slow-Fast Approach
    public Node findMid(Node head) { //helper 
        Node slow = head;
        Node fast = head;

        while(fast != null && fast.next != null) { //while(even case && odd case)->if any of condition becomes true then stop there and go out from the loop & return slow
            slow = slow.next; //+1
            fast = fast.next.next; // +2
        }
        return slow; //slow is my midNode
    }

    public boolean checkPalindrome() {//kichu pass korlam na bcz already LL ache
        if(head == null || head.next == null) {//if ll is empty or ! element exist then return true
            return true;
        }
        //step1 - find mid
        Node midNode = findMid(head);

        //step2 - reverse 2d half -> same code like reverse
        Node prev = null;
        Node curr = midNode;
        Node next;
        while(curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        Node right = prev;//Node right->head of right half; reverse hoyegele curr ta thake null e..ar prev ta thake last node e which is the head of the reverse node
        Node left = head;
        
        //step3 - check left half & rigt half
        while(right != null){
            if(left.data != right.data) {
                return false;
            }
            //if true
            left = left.next;
            right = right.next;
        }    
        return true;
    }
    public static void main(String[] args) {
        AllCodeLL ll = new AllCodeLL();
        ll.addFirst(2);
        ll.addFirst(1);
        ll.addLast(4);
        ll.addLast(5);
        ll.add(2, 3);

    //FOR CHECK PALINDROME -> TRUE 
        // ll.addLast(1);
        // ll.addLast(2);
        // ll.addLast(2);
        // ll.addLast(1);
        
        // ll.print(); //1->2->3->4->5->null
        // //System.out.println(ll.size); output = 5
        // ll.removeFirst(); Output : 2->3->4->5->null
        // ll.print();

        // ll.removeLast();
        // ll.print(); Output:2->3->4 , 5 is out, 1 is already out by removeFirst()

        //System.out.println(ll.size);

        ll.print(); //1->2->3->4->5

        //System.out.println(ll.itrSearch(3));
        //System.out.println(ll.itrSearch(10));

        //System.out.println(ll.recSearch(3));
        //System.out.println(ll.recSearch(10));

        // ll.reverse();
        // ll.print(); // 5->4->3->2->1->null

        // ll.deleteNthfromEnd(3);
        // ll.print(); // 1->2->4->5->null/

        ll.print();
        System.out.println(ll.checkPalindrome());
    }
} 
