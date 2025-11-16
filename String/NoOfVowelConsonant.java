//Question1: Count how many times lower case vowels occurred in a String entered by the user
import java.util.*;

public class NoOfVowelConsonant {
    public static void main(String[]args) {
        System.out.print("Enter a word: ");
        String str = new Scanner(System.in).next();
        int countVowel = 0;
        int countConsonant = 0;
        for(int i = 0; i<str.length(); i++) {
            char ch = str.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
                countVowel ++;
            }
            else {
                countConsonant++;
            }
        }
        System.out.println("count of vowels is :"+countVowel);
        System.out.println("count of consonant is :"+countConsonant);
    }
}

