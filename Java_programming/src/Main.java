import java.lang.*;
import java.util.Scanner;

public class Main {
    public static void marge(int[] arr,int fi,int ls){
        if(fi>=ls){
            return;
        }
            int mid=fi+(ls-fi)/2;  // 3 2 1 0
            marge(arr,fi,mid); // 0-3 = 0-2 = 0-1
            marge(arr,mid+1,ls);
            margeSort(arr,fi,mid,ls);
    }
    public static void margeSort(int[] arr, int fst,int mid,int lst){
        int[] temp=new int[lst-fst+1]; //
        int i=fst;
        int j=mid+1;
        int k=0;
        // comparing
        while(i<=mid && j<=lst){
            if(arr[i]<arr[j]){
                temp[k]=arr[i];
                k++;
                i++;
            }
            else {
                temp[k]=arr[j];
                k++;j++;
            }
        }
        //for left
        while(i<=mid){
            temp[k]=arr[i];
            i++; // 1 2
            k++; // 4 5
        }
        //for right
        while(j<=lst){
            temp[k]=arr[j];
            j++;
            k++;
        }
        for (k = 0, i=fst; k < temp.length; k++,i++) {
            arr[i]=temp[k];
        }
    }

    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int[] arr=new int[6];
        for (int i = 0; i < 6; i++) {
            arr[i]=input.nextInt();
        }
        marge(arr,0,5);

        for (int i = 0; i < 6; i++) {
            System.out.print(" "+arr[i]);
        }
    }
}