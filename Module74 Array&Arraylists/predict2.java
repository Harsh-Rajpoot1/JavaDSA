public class predict2 {
    public static void main(String[] args){
        int[] arr = {81,23,45,67,84,90,12,60};
        int mul = 1;

        for(int i=0; i<arr.length; i++){
            mul *= arr[i];
        }
        System.out.println(mul);
    }
}
