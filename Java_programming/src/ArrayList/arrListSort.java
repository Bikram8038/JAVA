package ArrayList;
import java.util.ArrayList;
import java.util.Collections;

public class arrListSort {
    public static void main(String[] args) {
        // collections = class  ***
        // collection = interface ***
        //Comparator = build function logic ***
        ArrayList<Integer> list=new ArrayList<>();
        list.add(4);
        list.add(2);
        list.add(1);
        list.add(7);
        list.add(3);
        System.out.println(list);

        // sorting ascending
        Collections.sort(list);
        System.out.println(list);

        // sorting Descending
        Collections.sort(list,Collections.reverseOrder()); //method 1
        list.sort(Collections.reverseOrder()); //method 2
        System.out.println(list);
    }
}
