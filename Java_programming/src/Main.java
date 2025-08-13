import java.lang.*;
class A{
    static int a;
    static String Name;
}

public class Main {
    public static void main(String[] args) {
        A.a=7;
        System.out.println(A.a);
        A.Name="Bikram";
        System.out.println(A.Name);
    }
}