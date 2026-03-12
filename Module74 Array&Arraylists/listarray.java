import java.util.ArrayList;
public class listarray{
    public static void main(String[] args){

        ArrayList<Integer> list = new ArrayList<>();
        System.out.println(list+" "+list.size());
         list.add(10);
         System.out.println(list+" "+list.size());
         list.add(58);
         System.out.println(list+" "+list.size());
         list.add(89);
         System.out.println(list+" "+list.size());
         list.remove(2);
         System.out.println(list+" "+list.size());
    }
}
