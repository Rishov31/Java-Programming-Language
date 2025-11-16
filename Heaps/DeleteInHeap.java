import java.util.ArrayList;

public class DeleteInHeap {
    static class Heap {
        ArrayList<Integer> arr = new ArrayList<>();

        public void add(int data) { // O(logn)
            // add at last
            arr.add(data);

            int x = arr.size() - 1; // x is child indx
            int par = (x - 1) / 2; // par index

            while (arr.get(x) < arr.get(par)) { // O(logn) //For Max heap < ta '>' hobe ar line 34, 38 er tai '<' hobe
                // swap
                int temp = arr.get(x);
                arr.set(x, arr.get(par));
                arr.set(par, temp);
                // after swaping child and parent value will change jehetu bar bar while loop
                // cholbe so,child parent ke thik rakhar jonno update those value again
                x = par;
                par = (x - 1) / 2;
            }
        }

        public int peek() {
            return arr.get(0);
        }

    // Delete in heap --
        public void heapify(int i) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int minIdx = i; //which is my root

            if (left < arr.size() && arr.get(minIdx) > arr.get(left)) { // left < arr.size() ->we write this bcz when we
                                                                        // are on the leaf node then we have no left
                                                                        // child or right child// so seo index ta exist e korbe na 
                minIdx = left;
            }

            if (right < arr.size() && arr.get(minIdx) > arr.get(right)) {
                minIdx = right;
            }

            if (minIdx != i) { // jokhon heap na bigre jabe then amra take thik korbo
                // swap root with min
                int temp = arr.get(i);
                arr.set(i, arr.get(minIdx));
                arr.set(minIdx, temp);
                // hote pare minIdx set hoye jayoar por nicher konno kono node gorbor hoye geche
                // -- So another call on minIdx which is now i
                heapify(minIdx);
            }
        }

        public int remove() {
            int data = arr.get(0);

            // step1 - swap first & last
            int temp = arr.get(0);
            arr.set(0, arr.get(arr.size() - 1));// last indx er value upore chole jabe at idx 0
            arr.set(arr.size() - 1, temp); // last idx e chole asbe 0th value

            // step2 - delete last
            arr.remove(arr.size() - 1);

            // step 3 - heapify
            heapify(0);
            return data;
        }

        public boolean isEmpty() {
            return arr.size() == 0;
        }
    }

    // FOR MAKING IT MAXHEAP ONLY I HAVE TO CHANGE LINE NO. 34 AND 38 -> ">" TO
    // "<".. AND CHANGE THE NAME OF minIdx to maxIdx
    public static void main(String[] args) {
        // Heap h = new Heap();
        // h.add(3);
        // h.add(4);
        // h.add(1);
        // h.add(5);

        // while(!h.isEmpty()) {
        // System.out.println(h.peek());
        // h.remove();

        Heap pq = new Heap();
        pq.add(3);
        pq.add(4);
        pq.add(1);
        pq.add(5);

        while (!pq.isEmpty()) {
            System.out.println(pq.peek());
            pq.remove();
        }
    }
}
