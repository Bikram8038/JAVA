import java.lang.*;

public class Main {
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
    public static void main(String[] args){
        int[] arr={1,2,3,4};
        subArray(arr);

    }
}