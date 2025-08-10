package Sorting;
import java.util.*;
public class Bubble_sort {
    public static void swap(int[] arr,int a,int b){
        int temp=arr[a];
        arr[a]=arr[b];
        arr[b]=temp;
    }
    public static void sorting(int[] arr,int n){
        for (int i = 0; i <n-1 ; i++) {
            for (int j = 0; j <n-1-i ; j++) {
                if(arr[j]>arr[j+1]){
                    swap(arr,j,j+1);
                }
            }
        }
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter array length : ");
        int n=input.nextInt();
        int[] arr=new int[n];
        System.out.print("Enter element : ");
        for (int i = 0; i <n; i++) {
            arr[i]=input.nextInt();
        }
        sorting(arr,n);
        System.out.print("elements : ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i]);
        }
    }
}
