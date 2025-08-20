import java.lang.*;

public class Main {
    public static void re(int n,int i,int j){
        if (n == 0) {
            System.out.println(" 1");
            return;
        }
        if(i==n+1) {
            return;
        }
        j*=i;
        System.out.println(" " +j);
        re(n,i+1,j);
    }
    public static void main(String[] args) {
        re(5,1,1);
    }
}