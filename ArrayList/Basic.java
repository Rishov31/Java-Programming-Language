import java.util.*;

public class Basic {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(); //ArrayList< clss(store Type) > object name/name of arrList = new(arrayList er space banalam) class name <>()->this call constructor    }
        //ArrayList<String> list2 = new ArrayList<>();
        //ArrayList<Boolean> list3 = new ArrayList<>();

        list.add(1); // add 1 in list
        list.add(2); // add 2 in list
        list.add(3);
        list.add(4);

        list.add(1, 9); // add 9 in index 1

        System.out.println(list);

        //Get operation
        int element = list.get(2);
        System.out.println(element);

        //Delete
        list.remove(2);
        System.out.println(list);

        //Set operation
        list.set(2, 10);
        System.out.println(list);

        //Contains operation
        System.out.println(list.contains(1));
        System.out.println(list.contains(11));
    }
}
