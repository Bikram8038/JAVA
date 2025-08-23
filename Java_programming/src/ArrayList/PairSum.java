// 2 Pointer approach for sorted ArrayList
package ArrayList;

import java.util.ArrayList;

public class PairSum {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);

        int target=5;
        int[] x=findSum(list,target);
        System.out.println(" Sum of "+target+" is : "+x[0]+" + "+x[1]);
    }
    public static int[] findSum(ArrayList<Integer> list, int tar){
        int[] sum=new int[2];
        int lp=0;
        int rp=list.size()-1;
        while (lp<rp){
            int temp=list.get(lp)+list.get(rp);
            if(temp==tar){
                sum[0]=list.get(lp);
                sum[1]=list.get(rp);
                return sum;
            }
            else if (temp<tar){
                lp++;
            }
            else
                rp--;
        }
        return sum;
    }
}
