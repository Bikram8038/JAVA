package Sorting;

import java.util.Scanner;

public class Selection_sort {
    public static void swap(int[] arr, int i,int small) {
        int temp=arr[i];
        arr[i]=arr[small];
        arr[small]=temp;
    }
    public static void selection(int[] arr,int n){
        for (int i = 0; i < n-1; i++) {
            int smallest=i;
            for (int j = i+1; j <n; j++) {
                if(arr[smallest]>arr[j]){
                    smallest=j;
                }
            }
                swap(arr,i,smallest);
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
        selection(arr,n);
        System.out.print("Elements : ");
        for (int i = 0; i < n; i++) {
            System.out.print(" "+ arr[i]);
        }
    }
}
