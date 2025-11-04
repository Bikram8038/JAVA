import java.util.*;
public class Main {
    public static int Knapsack(int[] value,int[] weight,int W){
        int[][] arr=new int[value.length][4];
        for (int i = 0; i < value.length; i++) {
            arr[i][0]=i;
            arr[i][1]=value[i];
            arr[i][2]=weight[i];
            arr[i][3]=value[i]/weight[i];
        }
        // sorting base on ratio
        Arrays.sort(arr,Comparator.comparing(o->o[3]));
        // putting value in W
        int val=0;
        int i=0;
        while (W>0){
            val+=arr[i][1];
            W-=arr[i][2];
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