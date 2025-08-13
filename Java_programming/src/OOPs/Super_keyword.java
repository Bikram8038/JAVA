// super(para); => use to access super class parameterized constructor
// super(); =>always make it into subclass constructor. Compiler automatic called, if you don't make super() also work.
package OOPs;
class Sup1{
    int id;
    Sup1(){ // non-parameter constructor
        System.out.println("Default Super constructor called");
        id=0;
    }
    Sup1(int x){ // parameter constructor
        this.id=x;
        System.out.println("Super constructor called by "+x);
    }
}

class Sup2 extends Sup1{
    Sup2(){
        super();   // compiler automatic called, if you don't make super() also work.
        System.out.println("Default Sup2 constructor called");
    }
    Sup2(int x){
        super(x); // call super parameterized constructor in super class
        System.out.println(x+"Sup2 constructor called");
    }
}
public class Super_keyword {
    public static void main(String[] args) {
        Sup2 s3=new Sup2();  // for default call
        Sup2 s2=new Sup2(5);  // passing parameter

    }
}
