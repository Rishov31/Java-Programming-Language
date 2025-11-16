import java.util.*;

public class switchcasemethod {
    /*public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        if(x == 0)
        {
            System.out.println("The number is 0");
        }
        else if(x<0){
            System.out.println("The number is negetive");
        }
        else{
            System.out.println("The number is positive");
        }
    }*/

    //Applying switch case in this code
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = (x>0) ? 1:-1;
        if(x==0)
        {
            y=0;
        }
        switch(y){
            case 0://this is nothing but if(y==0) 
                System.out.println("The number is 0");
                break;
            case 1:
                System.out.println("The number is positive");
                break;
            case -1:
                System.out.println("The number is negetive");
                break;
            }
    }

/*        //Another example
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        //  Input week number from user 
        System.out.println("Enter week number(1-7): ");
        int week = sc.nextInt();
        switch(week) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
            System.out.println("Invalid input ! Please enter week number between1-7.");
        }
    }*/
}

