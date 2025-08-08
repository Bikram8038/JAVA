package OOPs;
class Animall{
    String color;
    void eat(){
        System.out.println("eats");
    }
    void breadth(){
        System.out.println("Breadths");
    }
}
class mammals extends Animall{
    int leg;
}
class Dog extends mammals{
    String breed;
}
public class Animalss {
    public static void main(String[] args) {
        Dog boby=new Dog();
        boby.eat();
        boby.color="black";
        boby.leg=4;
        boby.breed="black dog";
        boby.breadth();
        System.out.println(boby.breed);
    }
}
