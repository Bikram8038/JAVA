package Arrays;

import java.util.Scanner;

public class MaxValue {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter array length : ");
        int n = input.nextInt();
        int[] arr=new int[n];
        System.out.print("Enter Element : ");
        for (int i = 0; i < n; i++) {
            arr[i]=input.nextInt();
        }
        int max=arr[0]; // for negative values
        for (int i = 0; i < n; i++) {
            max=Math.max(arr[i],max);
        }
        System.out.println(max);
    }
}
