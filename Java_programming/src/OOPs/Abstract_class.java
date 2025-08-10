// abstract is a method it can hide important details and showing useful things
// we can create constructor , function in abstract class.

package OOPs;
abstract class Animal{
    // create a constructor of abstract class ** first call here then parents class
    Animal(){
        System.out.println("You create a new animal ");
    }
    //  abstract methods there is an idea , where any class extends this class there have must be content this walk functions
    abstract void walk();
    public void eat(){
        System.out.println("they eat ");
    }
}
class Humans extends Animal{
    Humans(){
        System.out.println("create a human ");
    }
    public void walk(){
        System.out.println("walks on 2 legs");
    }
}
class Horse extends Animal{
    Horse(){
        System.out.println("create a horse ");
    }
    public void walk(){
        System.out.println("walks on 4 legs");
    }
}
public class Abstract_class {
    public static void main(String[] args) {
        Humans man=new Humans();
        man.walk();
        man.eat();
        Horse horse=new Horse();
        horse.walk();
        horse.eat();

//run time error-------------------
//        Animal newAni= new Animal();
//        newAni.walk();

    }
}
