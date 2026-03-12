public class studentarray{
    public static void main(String[] args){
        int[] arr = {100,23,67,89,34,45,70};
        int n = arr.length;
        System.out.println(n);

        for(int i=0;i<n;i++){
            if(arr[i]<35){
                System.out.print(i+" ");
            }
        }
    }
}