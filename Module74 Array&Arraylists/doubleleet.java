import java.util.*;
public class doubleleet{
    public static void main(String[] args){
        
       // ArrayList<Integer> arr = new ArrayList<>(6);
       Scanner sc = new Scanner(System.in);

        int[] arr ={3,-1,8,5,4,9,2};
        int x=9;
        
        for(int i=0;i<=arr.length;i++){
            for(int j=0;j<=arr.length;j++){
                if(arr[i]+arr[j]==x){
                    System.out.println(arr[i]+" "+arr[j]);
            }}
            System.out.println();
        }

    }
    
}
