import java.lang.*;
public class Main {
    public static void main(String[] args) {
    }
}

class Animal{
     String color;
    Animal(){
        System.out.println("create animal");
    }
    void setColor(String color){
        this.color=color;
    }
}
class Horse extends Animal{
    Horse(){
        System.out.println("create horse");
    }
}



