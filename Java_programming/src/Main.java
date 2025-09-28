import java.lang.*;

public class Main {

    public static void findBoundary(int[] arr){
        // for left boundary
        int[] lb=new int[arr.length];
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
        int[] rb=new int[arr.length];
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
        int total=0;
        for ( i = 0; i < lb.length; i++) {
            int minH=Math.min(lb[i],rb[i]);
            total+=(minH-arr[i]);
        }
        System.out.println(total);
    }
    public static void main(String[] args){
        int[] arrHeight={4,2};
        findBoundary(arrHeight);

    }
}