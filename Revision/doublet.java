import java.util.*;
public class doublet {
    public static void main(String[] args){

        int[] arr={5,8,-1,0,4,1,9};
        int x = 9;
        int n = arr.length;

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(arr[i]+arr[j]==x){
                    System.out.println(arr[i]+" "+arr[j]);
                }
            }
        }
    }
}
