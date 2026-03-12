public class Basicsofarray {
    public static void main(String[] args){
        int[] arr = new int[5];

        arr[0] = 10;
        arr[1] = 20;
        arr[2] = 30;
        arr[3] = 40;
        arr[4] = 55;

        System.out.println(arr[2]);
        arr[2] = 40;
        arr[2] *=5;
        System.out.println(arr[2]);
    }
}
