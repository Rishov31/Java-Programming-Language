public class FindSubsets {
    public static void findSubsets(String str, String ans, int i) {// i is index jeta letter gulo ke jiggasya 
        // base case                                               //korbe se subset e asbe na asbe na
        if(i == str.length()) {
            if(ans.length() == 0){
                System.out.println("null");
            } else {
            System.out.println(ans);
            }
            return;
        }

        //Yes choice(subset e aste chai)
        findSubsets(str, ans+str.charAt(i), i+1);
        //No choice
        findSubsets(str, ans, i+1);
    }
    public static void main(String args[]) {
        String str = "abc";
        findSubsets(str, "", 0);// ans ke suru te empty string e pass korechi
    }
}
