package ArrayList;

import java.util.ArrayList;

public class ArrayList2D {
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> mainlist= new ArrayList<>();
        
        ArrayList<Integer> list1=new ArrayList<>();
        list1.add(1);list1.add(2);list1.add(3);
        
        ArrayList<Integer> list2=new ArrayList<>();
        list2.add(4);list2.add(5);list2.add(6);
        
        mainlist.add(list1); // add list1 in main list
        mainlist.add(list2);

        System.out.println(mainlist);
        for (int i = 0; i < mainlist.size(); i++) {
            ArrayList<Integer> curList=mainlist.get(i);
            for (int j = 0; j <curList.size() ; j++) {
                System.out.print(curList.get(j)+" ");
            }
            System.out.println();
        }
    }
}
