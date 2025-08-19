package BackTracking;

import java.util.Scanner;

class Simple {
    public static void changeVal(int[] arr,int i, int n) {
        if(i==n+1){
            System.out.println();
            return;
        }
        arr[i]=i+1;

        changeVal(arr,i+1,n);
        System.out.print(" "+arr[i]);
        arr[i]-=2;
        System.out.println(" "+arr[i]);
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter Array length : ");
        int n=input.nextInt();
        int[] arr=new int[n];
        changeVal(arr,0,n-1);
    }
}
