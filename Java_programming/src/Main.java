import java.lang.*;
import java.util.Scanner;

public class Main {
    public static void re(int n,int i,int j){
        if(n==0) {
            return;
        }
        int temp=i+j;
        System.out.print(" "+temp);
        i=j;
        j=temp;
        re(n-1,i,j);

    }
    public static void main(String[] args) {
        System.out.print(" 0");
        System.out.print(" 1");
        re(5,0,1);
//        System.out.println(n);
    }
}