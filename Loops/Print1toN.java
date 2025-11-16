import java.util.*;

public class Print1toN {
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the range of number:");
        int range = sc.nextInt();
        int counter =1;

        while(counter <= range) {
            System.out.print(counter + " ");
            counter++;
        }
        System.out.println();
    }
}
