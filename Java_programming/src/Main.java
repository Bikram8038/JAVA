import java.lang.*;

public class Main {
    // left max boundary
    public static int[] lb={0,0,0,0,0,0,0};
    // right max boundary
    public static int[] rb={0,0,0,0,0,0,0};
    public static void findBoundary(int[] arr){
        // for left boundary
        int i=0,j=0;
        while(j!=arr.length){
            if(arr[i]<=arr[j]){
                lb[j]=arr[j];
                i=j;
            }
            else{
                lb[j]=arr[i];
            }
            j++;
        }
        // for left boundary
        i= arr.length-1;
        j= arr.length-1;
        while(j>=0){
            if(arr[i]<arr[j]){
                rb[j]=arr[j];
                i=j;
            }
            else{
                rb[j]=arr[i];
            }
            j--;
        }
    }
    public static void main(String[] args){
        int[] arrHeight={4,2,0,6,3,2,5};
        findBoundary(arrHeight);
        int total=0;
        for (int i = 0; i < lb.length; i++) {
            int minH=Math.min(lb[i],rb[i]);
            total+=(minH-arrHeight[i]);
        }
        System.out.println(total);

    }
}