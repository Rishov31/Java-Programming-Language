import java.util.*;
 
// see video and correct it


public class BasicsOpps {
    public static void main(String args[]) {
        Pen p1 = new Pen();// new diye memory r modhye jaiga korchi jate pen er properties store thakbe
        p1.setColor("Blue");
        //System.out.println(p1.color); // use dot operator for object property
        System.out.println(p1.getColor());
        p1.setTip(5);
        System.out.println(p1.tip);
        p1.color = "Yellow";
        System.out.println(p1.getColor);

        // BankAccount myAcc = new BankAccount();
        // myAcc.username = "rishovsaha";
        //myAcc.password = "abcdef"; -> this show error bcz password only sei class ei simaboddho
        
     }   
}

// class BankAccount {
//     public String username; // All can see user name
//     private String passwor; // class er biyre keo dekhte pabe na
// }

//blue print of pen
 class Pen {
    public char[] getColor;
    String color;
    int tip;

    void setColor(String newColor) {
        color = newColor;
    }

    public char[] getColor() {
        return null;
    }

    void setTip(int newTip) {
        tip = newTip;
    }
 }

class Student {
    String name;
    int age;
    float percentage; // cgpa

    void calcPercentage(int phy, int math, int chem) {
        percentage = (phy + chem + math) / 3;
    }
}