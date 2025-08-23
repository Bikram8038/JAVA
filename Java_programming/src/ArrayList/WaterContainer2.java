// 2 pointer approach
package ArrayList;
import java.util.ArrayList;

public class WaterContainer2 {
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
    public static int maxContaint(ArrayList<Integer> height){
        int maxWater=0;
        int lp=0;
        int rp=height.size()-1;
        while (lp<rp){
            int min=Math.min(height.get(lp),height.get(rp) );
            int len=rp-lp;
            int currWater=min*len;
            maxWater=Math.max(maxWater,currWater);
            if(height.get(lp)< height.get(rp)){
                lp++;
            }else
                rp--;
        }
        return maxWater;
    }
}
