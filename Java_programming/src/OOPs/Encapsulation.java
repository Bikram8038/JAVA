//Encapsulation : Data nad function combine in an entity.
// its means making class and object is encapsulation
package OOPs;
class Human{
    String name;
    int age;
}
public class Encapsulation {
    public static void main(String[] args) {
        Human man=new Human();
        man.name="BIKRAM PAL";
        man.age=22;
        System.out.println(man.name);
        System.out.println(man.age);
    }
}
