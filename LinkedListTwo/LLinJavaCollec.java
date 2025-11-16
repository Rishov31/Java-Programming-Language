import java.util.*;

public class LLinJavaCollec {
    public static void main(String[] args) {

        //creat - obj use class like Integer, Float..not use int , boolean
        LinkedList<Integer> ll = new LinkedList<>();

        //add
        ll.addLast(1);
        ll.addLast(2);
        ll.addFirst(0);
        //0->1->2
        System.out.println(ll);
        //remove
        ll.removeLast();
        ll.removeFirst();
        System.out.println(ll);
    }
}
