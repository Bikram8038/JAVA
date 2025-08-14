import java.lang.*;
import java.util.Scanner;

public class Main {
    public static int re(int n){
        if(n==0||n==1){
            return 1;
        }
//        int hor=re(n-j,m-i,i,j);
//        int ver=re(n-i,m-j,i,j);
        int hor=re(n-1);
        int ver=re(n-2);

        return hor+ver;
    }
    public static void main(String[] args) {
        int n=4,m=7;
        int i=2,j=3;
        System.out.println(re(n));
    }
}