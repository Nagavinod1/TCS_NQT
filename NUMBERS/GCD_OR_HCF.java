package NUMBERS;
public class GCD_OR_HCF {
    public static int Gcd(int a,int b){
        if(b==0)
            return Math.abs(a);
        return Gcd(b,a%b);
    }
    public static void main(String[] args){
        int a = 24;
        int b = 36;
        int c = 60;
        int res = Gcd(Gcd(a,b),c);

        System.out.print(res + " ");
    }
}