package NUMBERS;

public class Armstrong {
    public static void main(String[] args){
        int n = 153;
        int cp=n;
        int sum=0;
        while(n>0){
            int digit = n%10;
            sum+=digit*digit*digit;
            n=n/10;
        }
        if(cp ==sum){
            System.out.println("Armstrong");
        }
    }
}
