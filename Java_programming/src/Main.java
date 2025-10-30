import java.lang.*;
public class Main {
    public static void main(String[] args) {
        int[] arr={2,3,2,1,1,1,1};
        int n=mjcount(arr,0, arr.length-1);
        System.out.println(n);
    }
    public static int recursion(int[] arr,int num,int lo,int hi) {
        int count=0;
        for (int i = lo; i <=hi ; i++) {
            if(arr[i]==num){
                count++;
            }
        }
        return count;
    }
    public static int mjcount(int[] arr,int lo,int hi){
        if(lo==hi){
            return arr[lo];
        }

        int mid=(hi-lo)/2 + lo;
        int left=mjcount(arr,lo,mid);
        int right=mjcount(arr,mid+1,hi);

        if(left==right){
            return left;
        }

        int leftcount=recursion(arr,left,lo,hi);
        int rightcount=recursion(arr,right,lo,hi);

        return leftcount > rightcount ? left : right;
    }
}



