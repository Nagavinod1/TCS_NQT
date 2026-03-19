package NUMBERS;
import java.util.*;
public class BinaryToDecimal {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int bin = sc.nextInt();
        String deci=Integer.toString(bin);
        int dec=0;
        int base=1;//2^0
        while(bin>0){
            int digit=bin%10;
            dec+=digit*base;
            base = base*2;
            bin=bin/10;

        }
        
        System.out.println("decimal :"+dec);
        System.out.println(Integer.parseInt(deci,2));
    }
}
