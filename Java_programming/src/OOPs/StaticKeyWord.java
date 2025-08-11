package OOPs;
class Student{
    String name;
    static String schoolname;
     String getter(){
        return this.name;
    }
    void seter(String name){
         this.name=name;
    }

}
public class StaticKeyWord {
    public static void main(String[] args) {
        Student s1=new Student();
        s1.schoolname="BIT";
        Student s2=new Student();
        System.out.println(s2.schoolname);
    }
}
