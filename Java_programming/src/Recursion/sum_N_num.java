package Recursion;

import java.util.Scanner;

public class sum_N_num {
    static int printsum(int n,int sum) {
        if(n==0){
            return sum;
        }
        System.out.print(sum+"+"+ n + "=");
        sum+=n;
        System.out.println(sum+" ");
        return printsum(n-1,sum);
    }

    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n=input.nextInt();
        int sum=0;
        int result=printsum(n,sum);
        System.out.print("result is : "+result);
    }
}
