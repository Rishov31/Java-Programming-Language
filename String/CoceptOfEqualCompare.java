public class CoceptOfEqualCompare {
    public static void main(String args[]) {
        String s1 = "tony";
        String s2 = "tony";
        String s3 = new String ("tony");
        
//         if(s1 == s2) {
//             System.out.println("Strings are equal");
//         } else {
//             System.out.println("Strings are not equal");
//         }
//          -> This will return Strings are equal.

//         if(s1 == s3) {
//             System.out.println("Strings are equal");
//         } else {
//             System.out.println("Strings are not equal");
//         }
         //-> This will return Strings are not equal.(s1 != s3)

         if(s1.equals(s3)) { // .equal return a boolean type value like true or false
            System.out.println("Strings are equal");//This return s1 and s3 are equal because .equal function 
         }                                           // sudhu value check kore
         else {
            System.out.println("Strings are not equal");
         }
     }
 }
