package Arrays;

public class maxSubarraySum {
    static void subArray(int[] arr){
        int max=Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length ; j++) {
                int sum=0;
                for (int k = i; k <=j ; k++) {
                    System.out.print(arr[k]+" ");
                    sum+=arr[k];
                }
                if(sum>max){
                    max=sum;
                }
                System.out.println("  => sum "+sum);
            }
            System.out.println();
        }
        System.out.println("Max sum is : "+max);
    }
    /// ***************************************************************************
    public static void KadansAlgo(int[] arr){
        //chacking all elements of array are negative value
        if(checkNegative(arr)){
            return;
        }
        // kadans  algo
        int ms=Integer.MIN_VALUE;
        int cs=0;
        for (int i = 0; i < arr.length; i++) {
            cs=cs+arr[i];
            if(cs<0){
                cs=0;
            }
            ms=Math.max(ms,cs);
        }
        System.out.println("Kadans : Max subArray sum is : "+ ms);
    }
    public static boolean checkNegative(int[] arr){
        int max=Integer.MIN_VALUE;
        int val=0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>0){
                return false;
            }
            val=arr[i];
            max=Math.max(val,max);
        }
        System.out.println("Max value(sum) is :"+max);
        return true;
    }
    public static void main(String[] args){
        int[] arr={-4,-1,-2,-3,2};
        subArray(arr);
        KadansAlgo(arr);
    }
}
