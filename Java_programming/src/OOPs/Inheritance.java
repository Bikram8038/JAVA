//Inheritance
//1. single level inh. => Base class -> derived class
//2. Multi Level inh. => Base class -> derived1 class -> derived2 class.
//0. Multiple inh. =>Not allow in java -> solution use Interface ( A class inh. property and methods to derived class B & C )
//3. Hierarchical inh. => Base class -> derived class 1 : Base class -> derived class 2 : Base class -> derived class3
//4. Hybrid inh. => mixed of all inh.
package OOPs;
//---base class (parent)
class Shape{
    public void area(){
        System.out.println(" Display area : ");
    }
}
//---subclass (child)
class Triangle extends Shape{       //  single level inheritance ------------------------
    public void area(int l,int h){
        System.out.println(0.5*l*h);
    }
}
class EquilateralTriangle extends Triangle{    //  Multi level inheritance-----------------------
    public void area(int l,int h){
        System.out.println(0.5*l*h);
    }
}
class Circle extends Shape{  // Hierarchical inheritance --------------------------------
    public void area(int r){
        System.out.println(3.14*r*r);
    }
}

public class Inheritance {
    public static void main(String[] args) {
        Triangle new1=new Triangle();

        System.out.println(new1);
    }
}
