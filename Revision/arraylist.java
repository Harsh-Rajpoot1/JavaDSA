import java.util.ArrayList;
public class arraylist {
    public static void main(String[]args){

        ArrayList<Integer> list = new ArrayList<>(6);
        list.add(0,10);
        System.out.println(list+" "+list.size());
         list.add(1,20);
        System.out.println(list+" "+list.size());
         list.add(2,30);
        System.out.println(list+" "+list.size());
         list.add(3,40);
        System.out.println(list+" "+list.size());
         list.add(4,50);
        System.out.println(list+" "+list.size());

        list.remove(2);
        System.out.println(list+" "+list.size());
    }

    
}
