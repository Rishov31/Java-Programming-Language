// import java.util.ArrayList;
// import java.util.Collections;
import java.util.*;

public class SortingArrList {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(5);
        list.add(9);
        list.add(3);
        list.add(6);

        System.out.println(list);
        Collections.sort(list); //ascending
        System.out.println(list);

        //descending order
        Collections.sort(list, Collections.reverseOrder()); 
    // .reverseOrder -> this is a Comparator which is a fnxn in java which define the sorting logic
        System.out.println(list);
    }
}
