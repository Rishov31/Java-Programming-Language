public class AbstarctClass {
    public static void main(String args[]) {
        Horse h = new Horse();
        h.eat();
        h.walk();
        System.out.println(h.color);

        // Chicken c = new Chicken();
        // c.eat();
        // c.walk();
        
    }
}
abstract class Animal {
    String color;

    Animal() { // This is a constructor
        color = "brown";
    }
    void eat() { // eat name ka ek non-abstract function banaya
        System.out.println("Animal eats");
    }
// For abstract method
    abstract void walk(); // only gives idea not implementation
}

//Now creat a subclass
class Horse extends Animal {
    void changeColor() {
        color = "dark brown";
    }
    void walk() {
        System.out.println("walk on 4 legs");
    }
}

class Chicken extends  Animal {
    void changeColor() {
        color = "Yellow";
    }
    void walk() {
        System.out.println("Walk on 2 legs");
    }
}