import java.lang.*;
import java.util.concurrent.SubmissionPublisher;
class A{
    int a;
    void Father(){
        System.out.println("B1");
    }
    A(){  // non parameterized constructor
        System.out.println("Created");
    }
    A(int a){
        this.a=a;
        System.out.println("call in A by a"+a);
    }
}
//class B extends A{
//    void Father(){
//        System.out.println("B2");
//    }
//    B(int a){
//        System.out.println("fa");
//    }
//}

public class Main {
    public static void main(String[] args) {
        A b1=new A(5);
        b1.a=4;
        System.out.println(b1.a);
    }
}