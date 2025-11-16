public class WordUpperCase {
    public static String toUpperCase(String str) { //O(n)
        StringBuilder sb = new StringBuilder("");  //initialize the string builder by an empty string

        char ch = Character.toUpperCase(str.charAt(0)); //make capital -> the first letter and add it to sb
        sb.append(ch);

        for(int i=1; i<str.length(); i++) {
            if(str.charAt(i) ==' ' && i<str.length()-1 ) {//if(str.charAt(i) == " ") {  =>  str.charAt(i) returns a char, but " " is a String. You cannot compare a char with a String using ==.
                                                        //✅ Correct version: str.charAt(i) == ' ' (use single quotes for characters).    ` space er porer letter ta capital hobe
                sb.append(str.charAt(i)); // empty space append kardo
                i++;
                sb.append(Character.toUpperCase(str.charAt(i))); // uppercase convert
            } else {
                sb.append(str.charAt(i));
            }
        }
        return sb.toString();// use .toString for convert sb(which is an object) to string
    }

    public static void main(String arg[]) {
        String str = "hi, i am rishov";
        System.out.println(toUpperCase(str));
    }
}
