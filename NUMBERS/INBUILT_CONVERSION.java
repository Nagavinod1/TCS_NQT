package NUMBERS;


public class INBUILT_CONVERSION {
    public static void main(String[] args){
        String a="111001";
        //Decimal convertions from 2 8 16
        System.out.println(Integer.parseInt(a,2));//bin to decimal
        System.out.println(Integer.parseInt(a,8));//octal to decimal
        System.out.println(Integer.parseInt(a,16));//hexadeci to decimal
        int decimal =Integer.parseInt(a,2);
        String Bin2Octal=Integer.toOctalString(decimal);//bin to octal(bin to decimal then decimal to octal )
        System.out.println("BINARY TO OCTAL IS : "+Bin2Octal);
        //octal to binary
        String octal = Bin2Octal;
        int deci_from_octal=Integer.parseInt(octal,8);
        String octal_to_binary=Integer.toBinaryString(deci_from_octal);
        System.out.println("octal_to_binary is : "+octal_to_binary);
        System.out.println("Octal to decimal is : "+deci_from_octal);
        

    }
}
