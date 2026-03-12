import java.util.*;
public class Arrayloop {
    public static void main(String[] args){
     Scanner sc = new Scanner(System.in);
        
     int[] arr = new int[8];
     for(int i=0;i<=7;i++){
        arr[i] = sc.nextInt();
       }

     for(int i=0;i<=7;i++){
        System.out.println(arr[i]+" ");
     }
 
    }
}
