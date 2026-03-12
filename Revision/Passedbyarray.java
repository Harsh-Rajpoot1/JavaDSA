public class Passedbyarray {
    public static void main(String[] args){
        int[] arr = {10,20,30,40,50};
        System.out.println(arr[1]);
        change(arr);
        System.out.println(arr[1]);
    }

    public static void change(int[] x){
        x[1] = 90;
    }
}
