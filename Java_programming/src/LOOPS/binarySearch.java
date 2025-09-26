package LOOPS;

import java.util.Scanner;

public class binarySearch {
    public static boolean BinaryS(int[] arr,int n){
        int first=0,last= arr.length-1;
        while (first<=last){
            int mid=first+(last-first)/2;
            if(arr[mid]==n){
                return true;
            }
            if(arr[mid]<n){
                first=mid+1;
            }
            else {
                last = mid - 1;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int[] arr={1,2,3,4,5,6,7,8,9};
        int n= input.nextInt();
        boolean res=BinaryS(arr,n);
        if (res){
            System.out.println("element was found");
        }
        else
            System.out.println("Not found");
    }
}
