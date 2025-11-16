public class CompressString {
    public static String compress(String str) {
        String newStr ="";

        for(int i=0; i<str.length(); i++) {//O(n)
            Integer count = 1; // ei count ke string er sathe append korte(convert into string so for use .toString)
                              // hobe tai surutei Integer class niye niyechi -> so not take 'int count = 1' bcz .toString convert an object into string 
            while(i<str.length()-1 && str.charAt(i) == str.charAt(i+1)) {
                count++;
                i++;
            }
            newStr += str.charAt(i);
            if(count > 1) {
                newStr += count.toString();
            }
        }
        return newStr;
    }
    public static void main(String args[]) {
        // String str = "aaaabbcccdd";
        String str = "aaaabbcccdd";
        System.out.println(compress(str));
    }
}
