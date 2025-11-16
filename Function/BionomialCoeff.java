public class BionomialCoeff {
    // public static int factorial(int n) {
    //     int f = 1;
    //     for(int i=1; i<=n; i++){
    //         f = f*i;
    //     }
    //     return f;
    // }

    //factorial recursively
    public static int fact(int n) {
        if(n == 0 || n == 1 ) {
            return 1;
        }
        return n*fact(n-1);
    }
    public static int bioCoeff(int n, int r) {
        // int fact_n = factorial(n);
        // int fact_r = factorial(r);
        // int fact_nmr = factorial(n-r);

        // int bioCoeff = fact_n / (fact_r * fact_nmr);
        //return bioCoeff;

        //return factorial(n) / (factorial(r) * factorial(n-r));
        return fact(n) / (fact(r) * fact(n-r));
    }
    public static void main(String args[]){
        System.out.println(bioCoeff(5,2));
    }
}
