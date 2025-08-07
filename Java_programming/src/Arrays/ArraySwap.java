package Arrays;

import java.util.Scanner;

public class ArraySwap {
    public static void swap(int len, int[] a, int[] b){
        for (int i = 0; i <len ; i++) {
            int temp=a[i];
            a[i]=b[i];
            b[i]=temp;
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter len : ");
        int n= input.nextInt();
        int[] arr1=new int[n];
        int[] arr2=new int[n];
        System.out.print("Enter arr1 elements : ");
        for (int i = 0; i <n ; i++) {
            arr1[i]=input.nextInt();
        }
        System.out.print("Enter arr2 elements : ");
        for (int i = 0; i <n ; i++) {
            arr2[i]=input.nextInt();
        }

        swap(n,arr1,arr2); // swap function

        System.out.print("Arr1 elements are : ");
        for (int i = 0; i <n ; i++) {
            System.out.print(" "+arr1[i]);
        }
        System.out.println();
        System.out.print("Arr2 elements are : ");
        for (int i = 0; i <n ; i++) {
            System.out.print(" "+arr2[i]);
        }
    }
}
