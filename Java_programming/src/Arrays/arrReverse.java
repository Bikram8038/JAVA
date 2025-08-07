package Arrays;

import java.util.Scanner;

public class arrReverse {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter len : ");
        int n = input.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter arr elements : ");
        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }
        for (int i = 0; i <= n/2; i++) {
            int temp = arr[i];
            arr[i]=arr[n-1-i];
            arr[n-1-i]=temp;
        }
        System.out.print("Array reverse : ");
        for (int i = 0; i < n; i++) {
            System.out.print(" "+arr[i]);
        }
    }
}
