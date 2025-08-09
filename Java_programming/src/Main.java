import java.lang.*;
import java.util.concurrent.SubmissionPublisher;
class A{
    void Father(){
        System.out.println("B1");
    }
}
class B extends A{
    void Father(){
        System.out.println("B2");
    }
}
class Boy extends B{
    String ram;
}
public class Main {
    public static void main(String[] args) {
        Boy a1=new Boy();
        a1.Father();
    }
}