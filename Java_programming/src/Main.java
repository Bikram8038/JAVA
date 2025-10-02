import java.lang.*;

public class Main {
    public static int findTotalWater(int[] height){
        int n= height.length;
        //find left boundary
        int[] leftB=new int[n];
        leftB[0]=height[0];
        for (int i = 1; i < n; i++) {
            if(leftB[i-1]<height[i]){
                leftB[i]=height[i];
            }
            else
                leftB[i]=leftB[i-1];

        }
        //find right boundary
        int[] rightB=new int[n];
        rightB[n-1]=height[n-1];
        for (int i = n-2; i>=0 ; i--) {
            if(rightB[i+1]<height[i]){
                rightB[i]=height[i];
            }
            else
                rightB[i]=rightB[i+1];
        }
        //calculate water
        int waterLevel=0;
        int totalWater=0;
        for (int i = 0; i < n; i++) {
            waterLevel=Math.min(leftB[i],rightB[i]);
            totalWater+=(waterLevel-height[i]);
        }
        return totalWater;
    }

    public static void main(String[] args){
        int[] height={0,1,0,2,1,0,1,3,2,1,2,1};
        int val=findTotalWater(height);
        System.out.println(val);
    }
}