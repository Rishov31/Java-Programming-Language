public class Basic {
    //For printing all cahrecter 
    public static void printLetters(String str) {
        for(int i=0; i<str.length(); i++){ //don't forget to add () after .length
            System.out.print(str.charAt(i) + " ");
        }
        System.out.println();
    }
    public static void main(String args[]) {
        //Define string
        // char arr[] = {'a', 'b', 'c', 'd'};
        // String str1 = "abcd";
        // String str2 = new String ("xyz");

        //Strings are IMMUTABLE

        //input
        // Scanner sc =new Scanner(System.in);
        // String name;
        // name = sc.next();//.next take only a single word so we use->
        // name = sc.nextLine();
        // System.out.println(name);

        //For Finding length

        // String fulName = "Tony Stark";
        // System.out.println(fulName.length()); // Don't forget to use () after length

        //Concatenation...
        // String firstName = "Rishov";
        // String lastName = "Saha";
        // String fulName = firstName + " " + lastName;
        // System.out.println(fulName);

        //For knowing which letter in which index..
        String firstName = "Rishov";
        String lastName = "Saha";
        String fulName = firstName + " " + lastName;
        //System.out.println(fulName.charAt(1));

        printLetters(fulName);
        }    
    }

