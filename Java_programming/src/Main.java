import java.lang.*;
import java.util.*;

public class Main {
    public static int resursion(int n){
        if(n==0){
            return 0;
        }
        if(n==1){
            return 1;
        }
        return resursion(n-1)+resursion(n-2);
    }
    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            int n=resursion(i);
            System.out.println(n);
        }
    }
}