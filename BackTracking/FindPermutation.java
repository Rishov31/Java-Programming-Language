public class FindPermutation{
    public static void findPermutation(String str, String ans) {
        //base case
        if(str.length() == 0) {// jokhon string puro khali hoye jabe
            System.out.println(ans);
            return;
        }
        //recursion
        for(int i=0; i<str.length(); i++) {
            char curr = str.charAt(i);//amader ei current char ke ans e add korte hobe but tar pore String str theke 
            //"abcde" = "ab"+"bd"(if we pick 'c' and remove it)             //current char ke delete korte hobe
            // if we pick ith char then baki string anar jonno
            String NewStr = str.substring(0, i)/*(This ending index is non-inclusive)*/ + str.substring(i+1);//i+1, diye kichu na likhleo n-1 kei bojhai
            findPermutation(NewStr, ans+curr);
        }
    }

        public static void main(String args[]) {
            String str = "abc";
            findPermutation(str, "");
        }
}
