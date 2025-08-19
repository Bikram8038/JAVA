package BackTracking;

import java.util.Scanner;

class Simple {
    public static void changeVal(int[] arr,int i, int n) {
        //base case
        if(i== arr.length){
            display(arr,n);
            return;
        }
        arr[i]=i+1;
        //recursion
        changeVal(arr,i+1,n);
        //backtracking
        arr[i]-=2;
    }
    public static void display(int[] arr, int n){
        for (int i = 0; i < n; i++) {
            System.out.print(" "+arr[i]);
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter Array length : ");
        int n=input.nextInt();
        int[] arr=new int[n];
        changeVal(arr,0,n);
        display(arr,n);
    }
}
