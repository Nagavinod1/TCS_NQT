public class Binomial_coefficient {
    public static int Factorial(int n){
        if(n<=1){
            return 1;
        }
        return n*Factorial(n-1);
    }
    public static void main(String[] args){
        //binomial coefficient n!/((n-r)!*r!)
        int n=Factorial(5);
        int r = Factorial(1);
        int n_r=Factorial(4);
        int ncr = n/((n_r)*r);
        System.out.print(ncr);

    }   
}
