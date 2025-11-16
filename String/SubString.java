public class SubString {
    public static String substring(String str, int si, int ei) {
        String substr = ""; //initialise with empty
        for(int i=si; i<ei; i++) { //si->starting index; ei->ending index
            substr += str.charAt(i);
        }
        return substr;
    }
    public static void main(String args[]) {
        //Substring 
        String str = "HelloWorld";
        System.out.println(substring(str, 0, 5));
    }
}
