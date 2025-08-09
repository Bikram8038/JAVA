package OOPs;
// Polymorphism -> 1. Compile time (Static) OverLoading ; 2. RunTime(Dynamic) OverRiding
// 1. Method OverLoading => Same name multiple function but something is difference like ( arguments , return type, num of argument, etc. )
// 2. Method OverRiding => Parent and child classes both contain same function name with a different definition.
class Polymors{  // OverLoading
    String name;
    int age;
    void printInfo(String name){
        System.out.println(this.name);
    }
    void printInfo(int age){
        System.out.println(this.age);
    }
    void printInfo(String name, int age){
        System.out.println(this.name +" "+ this.age);
    }
    void display(){
        System.out.println("Display 1");
    }
}
class Poly extends Polymors{ //OverRiding
    // same name function of parent class
    void display(){
        System.out.println("Display 2");
    }
}

public class polymorphism {
    public static void main(String[] args) {
        //OverLoading
        Polymors s1=new Polymors();
        s1.name="Bikram";
        s1.age=22;
        s1.printInfo(s1.age);
        s1.printInfo(s1.name);
        s1.printInfo(s1.name, s1.age);
        //OverRiding
        Poly p1=new Poly();
        p1.display();
    }
}
