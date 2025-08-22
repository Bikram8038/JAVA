package ArrayList;
import java.util.*;
public class createArrayList {
    public static void main(String[] args) {
        // java collection framework
        ArrayList<Integer> list=new ArrayList<>();
        ArrayList<String> list2=new ArrayList<>();
        // methods
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        System.out.println(list);
        list.add(0,10);

        // remove
        list.remove(3);
        System.out.println(list);

        //set
        list.set(2,3);
        System.out.println(list);

        // get elements
        System.out.println(list.get(0));

        //contains
        System.out.println(list.contains(1));  //element 1
        System.out.println(list.contains(10));

        // check size
        System.out.println(list.size());

        //print all values
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i)+" ");
        }
    }
}
