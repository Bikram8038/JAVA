import java.util.*;
public class Main {
    public static int Knapsack(int[] value,int[] weight,int W){
        double[][] ratio=new double[value.length][2];
        for (int i = 0; i < value.length; i++) {
            ratio[i][0]=i;
            ratio[i][1]=value[i]/(double)weight[i];
        }
        // sorting base on ratio
        Arrays.sort(ratio,Comparator.comparing(o->o[1]));
        // putting value in W
        int val=0;
        int i=0;
        while (W>=0){  //50 40 20
            if(arr[i][2]<=W){
                val+=arr[i][1];  //60 + 100 =160
                W-=arr[i][2]; //50-10=40-20=20
            }
            else{
                val+=
            }
            i++;
        }

        return val;
    }
    public static void main(String[] args) {
        int[] value={60,100,120};
        int[] weight={10,20,30};
        int W=50;
        int maxVal=Knapsack(value,weight,W);
        System.out.println(maxVal);
    }
}