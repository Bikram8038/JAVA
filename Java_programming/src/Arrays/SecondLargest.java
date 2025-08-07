package Arrays;

import java.util.Scanner;

public class SecondLargest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter len : ");
        int n=input.nextInt();
        int[] arr= new int[n];
        System.out.print("enter elements : ");
        for (int i = 0; i < n; i++) {
            arr[i]=input.nextInt();
        }
        int m=Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if(arr[i]>=m) {
                m = arr[i];
            }
        }
        int sm=Integer.MIN_VALUE;
        System.out.println("MAX value is : "+m);
        for (int i = 0; i < n; i++) {
            if(sm<arr[i] && arr[i]!=m){
                sm=arr[i];
            }
        }
        System.out.print("Second Max is :"+sm);
    }
}
