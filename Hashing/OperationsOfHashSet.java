import java.util.*;

public class OperationsOfHashSet {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();

        set.add(1);
        set.add(2);
        set.add(4);
        set.add(2);
        set.add(1);

        System.out.println(set);

        set.remove(2);

        if(set.contains(4)) {
            System.out.println("Set contains 4");
        }
        if(set.contains(3)) {
            System.out.println("Set contains 3"); //jehetu 3 set e nei tai kichui print hobe na 
        }

        System.out.println(set.size());
        set.clear(); //full khali hoye jabe
        System.out.println(set.size());
        System.out.println(set.isEmpty());
    }
}
