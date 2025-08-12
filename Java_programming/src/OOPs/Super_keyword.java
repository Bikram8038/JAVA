package OOPs;
class Sup1{
    String color="white";
    Sup1(){
        System.out.println("Super class called");
    }
}
class Sup2 extends Sup1{
    Sup2(){
        super();
        super.color="Brown";
        System.out.println("child class called ");
        System.out.println("child class color : "+ this.color);
    }
}
public class Super_keyword {
    public static void main(String[] args) {
      Sup2 s1=new Sup2();
    }
}
