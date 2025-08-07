package Arrays;

import java.util.Scanner;

public class ArrayRotation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter len : ");
        int n = input.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter arr elements : ");
        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }
        System.out.print("Number of rotate : ");
        int rot=input.nextInt();

        for (int i = 1; i <=rot ; i++) {
           int j=0;
           int temp=arr[j];
           while(j<n-1){
               arr[j]=arr[j+1];
               j++;
           }
           arr[j]=temp;
        }

        System.out.print("Array rotate : ");
        for (int i = 0; i < n; i++) {
            System.out.print(" "+arr[i]);
        }
    }
}
