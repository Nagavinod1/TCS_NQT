package NUMBERS;

public class LCM {
    public static int Gcd(int a,int b){
        if(b==0)
            return Math.abs(a);
        return Gcd(b,a%b);
    }
    public static int Lcm(int a,int b){
        return a*b/Gcd(a, b);
    }
    public static void main(String[] args){
        int a = 24;
        int b = 36;
        int c = 60;
        int resLCM = Lcm(Lcm(a,b),c);
        int resHCF = Gcd(Gcd(a,b), c);
        
        System.out.println(resLCM + " ");
        System.out.println(resHCF+" ");
    }
}