import java.util.*;

public class ImplementOfPQ {
    public static void main(String args[]) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(); //-> Output : 1 3 4 7
        //If I need most large number in highest priority
        //PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());-> Output : 7 4 3 1

        pq.add(3);//O(logn)
        pq.add(4);
        pq.add(1);
        pq.add(7);

        while(!pq.isEmpty()) {
            System.out.println(pq.peek());//highest priority-> O(1)
            pq.remove();//O(logn)
        }
    }
}
