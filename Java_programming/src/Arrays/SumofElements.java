package Arrays;

import java.util.Scanner;

public class SumofElements {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter array length : ");
        int n = input.nextInt();
        int[] arr= new int[n];
        int sum=0;
        System.out.print("Enter elements : ");
        for (int i = 0; i <n ; i++) {
            arr[i]= input.nextInt();
            sum+=arr[i];
        }
        System.out.println("Sum of Elements is : "+sum);
    }
}
