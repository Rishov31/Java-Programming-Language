import java.util.*;

public class PQforObject { // PURA YAAD KARLO
    static class Student implements Comparable<Student> { //class ke andar agar priority define karna ho too hume implement karna hai special interface (Comparable < classname >) 
        String name;
        int rank;

        public Student(String name, int rank) { // Constructor
            this.name = name;
            this.rank = rank;
        }

        //Function Overriding (Parent class er function ke child class implement kore) ->SEE OPPs chapter
        @Override
        public int compareTo(Student s2) { // Student s2 is a object
            return this.rank - s2.rank;
        }
    }
    public static void main(String args[]) {
        PriorityQueue<Student> pq = new PriorityQueue<>(); 

        pq.add(new Student("A", 4));
        pq.add(new Student("B", 5));
        pq.add(new Student("C", 2));
        pq.add(new Student("D", 12));

        while(!pq.isEmpty()) {
            System.out.println(pq.peek().name + " -> "+ pq.peek().rank);//highest priority-> O(1)
            pq.remove();//O(logn)
        }
    }
}

