package Sorting;

import java.util.Scanner;

public class Insertion_sort {
    public static void insertion(int[] arr,int n){
        for (int i = 1; i < n; i++) {
            int current=arr[i];
            int j=i-1;
            while (j>=0 && current<arr[j]){
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=current;
        }
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter length : ");
        int n= input.nextInt();
        System.out.print("Enter elements : ");
        int[] arr=new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=input.nextInt();
        }
        insertion(arr,n);
        System.out.print("Elements : ");
        for (int i = 0; i < n; i++) {
            System.out.print(" "+ arr[i]);
        }
    }
}
