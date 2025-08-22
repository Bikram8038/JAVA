package ArrayList;

import java.util.ArrayList;

public class SwapTwoVal {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(5);
        list.add(7);
        list.add(10);
        System.out.println(list);
        int idx1=1,idx2=3;
        swapVal(list,idx1,idx2);
    }
    public static void swapVal(ArrayList<Integer> list, int i, int j){
        int temp1=list.get(1);
        int temp2=list.get(3);
        list.set(1,temp2);
        list.set(3,temp1);
        System.out.println(list);
    }
}
