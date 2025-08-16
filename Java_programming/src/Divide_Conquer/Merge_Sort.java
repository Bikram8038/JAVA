package Divide_Conquer;

import java.util.Scanner;

public class Merge_Sort {
    public static void marge(int[] arr,int si,int mid,int li){
        int i=si;
        int j=mid+1;
        int[] temp=new int[li-si+1];
        int k=0;
        while(i<=mid && j<=li){
            if(arr[i]<arr[j]){
                temp[k]=arr[i];
                i++;
            }
            else{
                temp[k]=arr[j];
                j++;
            }
            k++;
        }
        while (i<=mid){
            temp[k]=arr[i];
            i++;k++;
        }
        while (j<=li){
            temp[k]=arr[j];
            j++;k++;
        }
        //Copy array , Temp to original array.
        for (k = 0, i=si; k < temp.length; k++,i++) {
            arr[i]=temp[k];
        }
    }
    public static void margeSort(int[] arr,int fi,int li){
        if(fi >= li){
            return;
        }
        int mid=fi+(li-fi)/2;
        margeSort(arr,fi,mid);
        margeSort(arr,mid+1,li);
        marge(arr,fi,mid,li);
    }

    public static void display(int[] arr){
        for (int j=0; j<arr.length ;j++) {
            System.out.print(arr[j]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter array length : ");
        int n=input.nextInt();
        int[] arr=new int[n];
        System.out.print("Enter Elements : ");
        for(int i = 0; i < n; i++) {
           arr[i]=input.nextInt();
        }
//        int[] arr={5,7,1,3,6,9,4,2};
        System.out.print("UnSorted : ");
        display(arr);
        margeSort(arr,0,arr.length-1);
        System.out.print("Sorted : ");
        display(arr);
    }
}
