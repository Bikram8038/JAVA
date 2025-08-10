import java.lang.*;
import java.util.concurrent.SubmissionPublisher;
abstract class A{
    int a;
    abstract void Father();
}
class B extends A{
    void Father(){
        System.out.println("father b ");
    }
}
class C extends B{
    void Father(){
        System.out.println(" Father c");
    }
}

public class Main {
    public static void main(String[] args) {
        B b=new B();
        b.Father();
        C c=new C();
        c.Father();
    }
}