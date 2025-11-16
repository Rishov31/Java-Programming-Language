public class stringbuild {
    public static void main(String args[]) {
        StringBuilder sb = new StringBuilder(""); //initialise with a empty string
        for(char ch='a'; ch<='z'; ch++) {
            sb.append(ch); // .append is used for akta string er piche onno string jorar jonno
        }
        System.out.println(sb); // ->output = abcdefghij.....
        System.out.println(sb.length());
    }
}
    //Time complexity = O(26)-> by string builder 
    //But if I use String then T.C = O(26 * n^2)=O(n^2)

