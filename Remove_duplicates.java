import java.util.*;
public class Remove_duplicates {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String line = sc.nextLine().trim();
        line=line.replaceAll("\\[|\\]","");
        String[] parts = line.split(" ");
        int[] arr = new int[parts.length];
        for(int i=0;i<parts.length;i++){
            arr[i]=Integer.parseInt(parts[i]);
        }
        int temp[] = new int[arr.length];
        Arrays.sort(arr);
        int j=0;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]!=arr[i+1]){
                temp[j++]=arr[i];
            }    
        }
        temp[j++]=arr[arr.length-1];
        for(int i=0;i<j;i++){
            System.out.print(temp[i]+" ");
        }

    }
}
