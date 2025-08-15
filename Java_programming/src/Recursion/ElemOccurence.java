// in an array a key how many occur
package Recursion;
import java.util.Scanner;

public class ElemOccurence {
    public static void printOcc(int[] arr, int key,int len){
        if(len==arr.length){
            return;
        }
        if(arr[len]==key){
            System.out.print(len+" ");
        }
        printOcc(arr,key,len+1);
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter Array len :");
        int n= input.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter Elements :");
        for (int i = 0; i < n; i++) {
            arr[i]=input.nextInt();
        }
        System.out.println("Enter Elements to find :");
        int k= input.nextInt();
        printOcc(arr,k,0);
    }
}
