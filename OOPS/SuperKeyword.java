public class SuperKeyword {
    public static void main(String args[]) {
        Horse h = new Horse();
        System.out.println(h.color);
    }
}

class Animal {
    String color;
    Animal() { //-> Constractor
        System.out.println("Animal constructor is called ");
    }
}

class Horse extends Animal {
    Horse() {
        super.color = "Brown";
        //super(); // This keyword will call Animal constructor
        System.out.println("Horse constructor is called");
    }
}
