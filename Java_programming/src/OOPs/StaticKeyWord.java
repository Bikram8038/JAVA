package OOPs;
class Student{
    String name;
    int id;
    static String schoolname;  // for only one time creation
     String getter(){
        return this.name;
    }
    void seter(String name){
         this.name=name;
    }

}
public class StaticKeyWord {
    public static void main(String[] args) { // only one main class exist in this package , we can't create multiple static class , there are only one time.
        Student s1=new Student();
        s1.schoolname="BIT";
        s1.seter("Bikram");
        String st=s1.getter();
        System.out.println(st);
        Student s2=new Student();
        System.out.println(s2.schoolname);
        s2.seter("Ram");
        st=s2.getter();
        System.out.println(s2.schoolname);
        System.out.println(st);
        Student s3=new Student();
        s3.schoolname="BIT2";
        System.out.println(s3.schoolname);
        System.out.println(s1.schoolname);
    }
}
