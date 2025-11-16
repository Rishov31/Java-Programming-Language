import java.util.*;

public class InsertInHeap {

    static class Heap {
        ArrayList<Integer> arr = new ArrayList<>();

        public void add(int data) { //O(logn)
            //add at last
            arr.add(data);

            int x = arr.size()-1; //x is child indx
            int par = (x-1)/2; //par index

            while(arr.get(x) < arr.get(par)) { //O(logn) -> bcz we can compair the inserting node logn times(bcz n number of node thakle log n level thake)
                //swap
                int temp = arr.get(x);
                arr.set(x, arr.get(par));
                //arr.set(x, arr.get(par));
                arr.set(par, temp);
            }
        }

        public int peek() {
            return arr.get(0);
        }
    }

    public static void main(String[] args) {
        Heap h = new Heap();
        h.add(3);
        h.add(4);
        h.add(1);
        h.add(5);
        
        System.out.println(h.peek());
    }
}
