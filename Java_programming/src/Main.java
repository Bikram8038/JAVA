import java.lang.*;
import java.util.Scanner;

public class Main {
    public static void re(int x,int n,int i){
        if(i==n+1){
            return;
        }
        System.out.print(x+"*"+i+"=");
        x*=i;
        System.out.println(x);
        re(x,n,i+1);
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        re(1,n,1);
    }
}