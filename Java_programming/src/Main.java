import java.lang.*;
import java.util.Scanner;

public class Main {
    public static int re(int n){
        if(n==0) {
//            System.out.println(" 0");
            return 0;
        }
        if(n==1){
//            System.out.println(" 1");
            return 1;
        }

        return re(n-1)+re(n-2);
    }
    public static void main(String[] args) {
       int n= re(8);
        System.out.println(n);
    }
}