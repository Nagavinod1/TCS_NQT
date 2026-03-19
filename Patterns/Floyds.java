package Patterns;
public class Floyds{
    public static void Character_pattern(int n){
        char c='A';
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(c+" ");
                c++;
            }
            System.out.println();
        }

    }
    public static void Half_Pyramid(int n){
        int a=1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(a+ " ");
                a++;
            }
            System.out.println();
        }
    }
    public static void main(String[] args){
        for(int i=1;i<=4;i++){
            for(int j=1;j<=i;j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
        Half_Pyramid(5);
        Character_pattern(5);
    }
}