import java.util.Arrays;
public class dubblet{
    public static void main(String[]args){

        int [] arr ={1,5,8,0,-1,4,9,6,3};
        int x = 9;
        int n = arr.length;

        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]+arr[j]==x){
                    System.out.println(arr[i]+" "+arr[j]);
                }
            }
        }
    }
}
