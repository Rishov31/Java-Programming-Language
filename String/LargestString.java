public class LargestString {
    public static void main(String args[]) {
        String fruits[] = {"apple","mango","banana"};

        String largest = fruits[0];//fruit[0] = apple
        for(int i=1; i<fruits.length; i++) { //i=1 theke start korbo mean compare first with largest(apple) & mango
            if(largest.compareTo(fruits[i]) < 0) { //if fruits[i] boro hoy largest er theke then fruits[i] ke
                largest = fruits[i];     // store korbo largest e
            }
        }
        System.out.println(largest); 
    }
}
