package ArrayList;

import java.util.ArrayList;

public class maxValue {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(4);
        list.add(2);
        list.add(7);
        list.add(9);
        list.add(1);
        int max=Integer.MIN_VALUE;
        // method 1
        System.out.println("MAX IS "+max);
        for (int i = 0; i <list.size() ; i++) {
            max=Math.max(max,list.get(i));
        }
        System.out.println("MAX IS "+max);
        // method 2
        for (int i = 0; i < list.size(); i++) {
            int temp=list.get(i);
            if (temp >= max) {
                max=temp;
            }
        }
        System.out.println("MAX IS "+max);
    }
}
