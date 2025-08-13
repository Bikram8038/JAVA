package haaaaaaaacks;
class A{
    static int a;
    static String Name;
    static void dis(){
        System.out.println("display");
    }
    A(){
        System.out.println("No");
    }
}
public class NULL1 {
    public static void main(String[] args) {
        A.a=7;
        System.out.println(A.a);
        A.Name="Bikram";
        System.out.println(A.Name);
        A.dis();
    }
}
