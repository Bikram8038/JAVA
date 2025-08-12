import java.lang.*;
import java.util.concurrent.SubmissionPublisher;
abstract class A{
    int a;
    A(int x){
        a=x;
    }
    abstract void Father();
    abstract void name();
}
class B extends A{
    B(int x) {
        super(x);
    }
    void Father(){

    }
    void name(){
        System.out.println("name");
    }
}
class C extends B{
    C(int c){
        super(c);
    }
    void Father(){

        System.out.println(" Father c");
    }

    @Override
    void name() {
        super.name();
    }
}

public class Main {
    public static void main(String[] args) {
        B b=new B(6);
        b.Father();
        C c=new C(9);
        c.Father();
    }
}