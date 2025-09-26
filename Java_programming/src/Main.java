import java.lang.*;
//import java.util.Scanner;

public class Main {
    static void find(int f,int l,int[] arr, int elem){
        int mid=f + (l-f)/2;
        if(l==f && arr[l]!=elem){
            System.out.println("Not found");
            return;
        }
        if(arr[mid]==elem){
            System.out.println("element was found idx "+ mid);
            return;
        }
        if(arr[mid]<elem){
            find(mid+1,l,arr,elem);
        }
        else {
            find(f, mid - 1, arr, elem);
        }

    }
  public static void main(String[] args){
    int[] arr={1,2,3,4,5,6,7,8,9};
    find(0, arr.length-1,arr,9);
  }
}