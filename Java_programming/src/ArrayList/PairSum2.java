package ArrayList;

import java.util.ArrayList;

public class PairSum2 {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(11);
        list.add(15);
        list.add(6);
        list.add(8);
        list.add(9);
        list.add(10);

        int target=15 ;
        int[] x=findSum(list,target);
        System.out.println(" Sum of "+target+" is : "+x[0]+" + "+x[1]);
    }
    public static int[] findSum(ArrayList<Integer> list,int tar){
        int[] sum=new int[2];
        int lp=0;
        int rp=list.size()-1;
        int len=list.size();
        //breaking point 15 > 6
        for (int i = 0; i < list.size(); i++) {
            if(list.get(i)> list.get(i+1)){
              lp=i+1; // small , staring
              rp=i; // large, Ending
              break;
            }
        }
        //find target valuen
        for(int i=0;i<len;i++){
            int temp= list.get(lp)+ list.get(rp);
            if (temp==tar){
                sum[0]= list.get(lp);
                sum[1]= list.get(rp);
                return sum;
            } else if (temp<tar) {
                lp=(lp+1)%len;
            }
            else
                rp=(len+(rp-1))%len;
        }

        return sum;
    }
}
