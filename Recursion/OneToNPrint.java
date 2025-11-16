public class OneToNPrint {
    public static void printInc(int n) {
        if(n == 1) { //Base case
            System.out.print(n+" ");
            return;
        }
        printInc(n-1); //First call then print
        System.out.print(n+" ");
    }
    public static void main(String args[]) {
        int n = 10;
        printInc(n);
    }
}
