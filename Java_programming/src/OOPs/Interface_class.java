// we can not add constructor or function on its .
package OOPs;
interface Animals{
    public void walk();
    void eat();
}
interface Herbivore{

}
class Chicken implements Animals,Herbivore{   // multiple inheritance
    public void walk(){
        System.out.println("walks on 2 legs");
    }
    public void eat(){
        System.out.println("they can eat");
    }
}
public class Interface_class {
    public static void main(String[] args){
        Chicken ch1=new Chicken();
        ch1.walk();
    }
}
