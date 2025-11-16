import java.util.*;

public class ImplementUsingJCF {
    public static void main(String[] args) {
        //Queue q = new Queue();
        Queue<Integer> q = new LinkedList<>();// Queue is a interface not class. Interface er Object hum khebhi
        q.add(1);                           //nehi bana sakte haan..tai Queue ko implement karne bali class(LL) er object banate parbo 
        q.add(2);                           //Queue ke java te duto class implement kore 1.LL 2.ArrayDeque
        q.add(3);

        while(!q.isEmpty()) { //jotokhon na khali hobe
            System.out.println(q.peek());
            q.remove();
        }
    }
}
