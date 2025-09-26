package Function;

import java.util.Scanner;

public class binarySearch {
    public static void find(int f,int l,int[] arr, int elem) {
        int mid = f + (l - f) / 2;
        if (l == f && arr[l] != elem) {
            System.out.println("Not found");
            return;
        }
        if (arr[mid] == elem) {
            System.out.println("element was found idx " + mid);
            return;
        }
        if (arr[mid] < elem) {
            find(mid + 1, l, arr, elem);
        } else {
            find(f, mid - 1, arr, elem);
        }

    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter range");
    }
}
