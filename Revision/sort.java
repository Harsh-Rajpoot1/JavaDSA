import java.util.*;
public class sort {
    public static void main(String[] args){
        int [] arr ={10,40,50,30,90,20,80,70};
        int n = arr.length;
        
        for(int i=0;i<n;i++){
           System.out.print(arr[i]+" "); //here we cannot use println or i<=n beacuse the array 
        }
        Arrays.sort(arr);
        System.out.println();

         for(int i=0;i<n;i++){
           System.out.print(arr[i]+" ");
        }
    }
}
