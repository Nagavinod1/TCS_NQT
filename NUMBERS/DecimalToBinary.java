package NUMBERS;

import java.util.Scanner;

public class DecimalToBinary {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        String res = Integer.toBinaryString(n); //direct inbuilt function
        int binary=0;
        int place=1;
        while(n>0){
            binary+=(n%2)*place;
            n=n/2;
            place*=10;
        }
        System.out.println(binary);
        
        System.out.println(res);
    }
}
