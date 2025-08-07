package Arrays;

import java.util.Scanner;

public class SumofTwoNumInArr {
    public static int[] twosum(int[] arr, int x){
        int len=arr.length;
        int[] result=new int[2];
        for (int i = 0; i < len; i++) {
            for (int j = 1; j < len; j++) {
                if(arr[i]+arr[j]==x){
                    result[0]=i;
                    result[1]=j;
                    return result;
                }
            }
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter len : ");
        int n = input.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter arr elements : ");
        for (int i = 0; i < n; i++) {
            arr[i]= input.nextInt();
        }
        System.out.print("Enter number of sum : ");
        int x= input.nextInt();
        int[] result=twosum(arr,x);
        System.out.print(x+" is sum of "+result[0]+" and "+result[1]);
    }
}
