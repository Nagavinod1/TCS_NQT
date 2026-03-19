import java.util.*;
public class second_min_and_max {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        String l = sc.nextLine();// [1,2,3,4,5,6]
        l=l.replaceAll("\\[|\\]","");
        String[] parts = l.split(",");
        int arr[]= new int[parts.length];
        for(int i=0;i<parts.length;i++){
            arr[i]=Integer.parseInt(parts[i]);
        }
        Arrays.sort(arr);
        System.out.print(arr[1] + " "); //second smallest 
        System.out.print(arr[parts.length-2]); //second Largest
    }
}