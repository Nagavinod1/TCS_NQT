import java.util.*;
public class Subset_to_another {
    public static void main(String[] args){
        int arr1[]={1,2,5,4,8,5,8};
        int arr2[]={2,4};
        boolean subset=true;
        for(int i=0;i<arr2.length;i++){
            boolean isfound=false;
            for(int j=0;j<arr1.length;j++){
                if(arr2[i]==arr1[j]){
                    isfound=true;
                    break;
                    
                }
            }
            if(!isfound){
                subset=false;
            }
        }
        if(subset == true){
            System.out.println("SUBSET");
        }
        else{
            System.out.println("NOT SUBSET");
        }
        
    }
}