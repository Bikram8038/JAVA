import java.lang.*;
import java.util.*;

public class Main {
    public static void resursion(int n,int l,String st){
       if(n==0){
           System.out.println(st);
           return;
       }
        resursion(n-1,0,st+"0");

       if(l==0){
           resursion(n-1,1,st+"1");
       }

    }
    public static void main(String[] args) {
        String st="";
        resursion(2,0,"");
//        System.out.println(num);
    }
}