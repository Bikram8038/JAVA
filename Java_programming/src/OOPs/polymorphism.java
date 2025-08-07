package OOPs;
//same name multiple function but something is difference like ( arguments , return type, num of argument, etc. )
class Polymors{
    String name;
    int age;
    public void printInfo(String name){
        System.out.println(this.name);
    }
    public void printInfo(int age){
        System.out.println(this.age);
    }
    public void printInfo(String name, int age){
        System.out.println(this.name +" "+ this.age);
    }

}
public class polymorphism {
    public static void main(String[] args) {
        Polymors s1=new Polymors();
        s1.name="Bikram";
        s1.age=22;
        s1.printInfo(s1.age);
        s1.printInfo(s1.name);
        s1.printInfo(s1.name, s1.age);


    }
}
