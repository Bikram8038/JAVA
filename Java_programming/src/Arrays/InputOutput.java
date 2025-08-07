package Arrays;

import java.util.Scanner;

public class InputOutput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter array length : ");
        int n=input.nextInt();

        int[] arr=new int[n];
        for (int i = 0; i <n ; i++) {
            System.out.print("Enter elements : ");
            arr[i]= input.nextInt();
        }
        System.out.print("Elements are : ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
