import java.util.*;

public class leapyear {
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input the year: ");
        int year = sc.nextInt();
        if(year%4 == 0) 
        {
            if(year%100 == 0) 
            {
                if(year%400 == 0)
                {
                    System.out.println("leap year");
                }
                else {
                    System.out.println(year+" is not a leapyear");
                }
            }
            else{
                System.out.println(year+" is leapyear");
            }
        }
        else{
        System.out.println(year+" is not a leapyear");
        }
    }
}

