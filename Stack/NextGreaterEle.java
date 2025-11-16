import java.util.*;

public class NextGreaterEle {
    public static void main(String[] args) { //O(n)
        int arr[] = {6, 8, 0, 1, 3};
        Stack<Integer> s = new Stack<>();
        int nxtGreater[] = new int[arr.length];

        for(int i=arr.length-1; i>=0; i--) {//we start from (n-1) for backward loop
            //Steps
            //1. while
            while(!s.isEmpty() && arr[s.peek()] <= arr[i]) { //[s.peak] is idx; but arr[s.peak] is number 
                s.pop();                                     // index store karna hai stack ke andar number nehi 
            }
            //2. if-else
            if(s.isEmpty()) {
                nxtGreater[i] = -1;
            } else {
                nxtGreater[i] = arr[s.peek()];
            }
            //3. push in 
            s.push(i);
        }
        // For print 
        for(int i=0; i<nxtGreater.length; i++) {
            System.out.print(nxtGreater[i] + " ");
        }
    }
}
// More Questin like this

//next Greater Right -> This code
//next Greater Left -> change line 9 loop - loop start from 0 to n
//next Smaller Right -> line 12 - while(!s.isEmpty() && arr[s.peek()] => arr[i]) - '=>' hobe mane ekhane boro element ke hatabo
//next Smaller Left -> line 9 loop keo 0 to n korbo ar  line 12 keo inevrse korbo 