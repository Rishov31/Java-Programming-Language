public class PrintBinStrings {
    public static void printBinString (int n, int lastPlace, String str) {
        //base case
        if(n == 0) {
            System.out.println(str);
            return;
        }
        //kaam
        // if(lastPlace == 0) { // Last place e 0 thakle 0 ar 1 dutoi bosate pari
        //     //sit 0 on chair n
        //     printBinString(n-1, 0, str.append("0"));
        //     printBinString(n-1, 1, str.append("1"));
        // } else { // Last place e 1 thakle  sudhu 0 bosate pari
        //     printBinString(n-1, 0, str.append("0"));
        // }

        //For more short 
        printBinString(n-1, 0, str+"0");
        if(lastPlace == 0) {
            printBinString(n-1, 1, str+"1");
        }
    }
    public static void main(String[] args) {
        printBinString(3, 0, "");//n = number of places
    }
}
