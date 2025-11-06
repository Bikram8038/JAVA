package Greedy_Algorithms;

import java.util.Arrays;
import java.util.Comparator;

public class fractional_knapsack {
    public static int Knapsack(int[] value,int[] weight,int W){
        double[][] ratio=new double[value.length][2];
        for (int i = 0; i < value.length; i++) {
            ratio[i][0]=i;
            ratio[i][1]=value[i]/(double)weight[i];
        }
        // (Ascending )sorting base on ratio
        Arrays.sort(ratio, Comparator.comparing(o->o[1]));
        // putting value in W
        int capacity=W;
        int finalVal=0;
        for (int i = ratio.length-1; i>=0 ; i--){  //50 40 20
            int idx =(int)ratio[i][0] ;
            if(weight[idx]<=capacity){
                finalVal+=value[idx];  //60 + 100 =160
                capacity-=weight[idx]; //50-10=40-20=20
            }
            else{
                finalVal+=(int)(ratio[i][1]*capacity);
                capacity=0;
                break;
            }

        }
        return finalVal;
    }
    public static void main(String[] args) {
        int[] value={60,100,120};
        int[] weight={10,20,30};
        int W=50;
        int maxVal=Knapsack(value,weight,W);
        System.out.println(maxVal);
    }
}
