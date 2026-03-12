import java.util.Scanner;

public class areaperimeter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the lenght:");
        int l = sc.nextInt();
        System.out.println("Enter the breadth:");
        int b = sc.nextInt();

        if(l==b){
            System.out.println("Area of rectangle");
            System.out.println(l*b);
        }
        if(l!=b){
            System.out.println("Perimeter of rectangle");
            System.out.println(2*(l+b));
        }
        if(l*b > 2*(l+*****b)){
            System.out.println("Area > perimeter");
        }
    }
}
