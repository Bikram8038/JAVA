//Time complexity = O(n^2)
package ArrayList;

import java.util.ArrayList;

public class WaterContainer {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(1);
        list.add(8);
        list.add(6);
        list.add(2);
        list.add(5);
        list.add(4);
        list.add(8);
        list.add(3);
        list.add(7);
        int max=maxContaint(list);
        System.out.println("container with most water = "+max);
    }
    public static int maxContaint(ArrayList<Integer> list){
        int min=0,len=0,con=0;
        //brute force
        for (int i = 0; i < list.size(); i++) {
            for (int j = i+1; j <list.size() ; j++) {
                min=Math.min(list.get(i), list.get(j));
                len=j-i;
                int temp=min*len;
                if (con<temp){
                    con=temp;
                }
            }
        }
        return con;
    }
}
