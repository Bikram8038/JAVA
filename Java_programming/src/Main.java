import java.lang.*;
class X{
    static int n;
    int s;
    X(int a, int b){
        n=a;
        s=b;
    }
    static void increment(){
        n=n-5;
//        s=s+5;
    }
    void decrement(){
        n-=5;
        s-=6;
    }
}
public class Main {
  public static void main(String[] args){
      X a=new X(10,10);
      System.out.println("n " +a.n);  //s10
      a.n=a.n+10;
      System.out.println("n " +a.n); //20
      a.increment();
      System.out.println("n " +a.n); // s15
      X b=new X(100,200);
      System.out.println(b.n); //100
      a.n=a.n+10;
      System.out.println("n " +a.s); //110
      a.increment();
      System.out.println("n " +b.s); // 105
  }
}