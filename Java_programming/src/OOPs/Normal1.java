package OOPs;
class Pen{
    String color;
    int tip;
    void setColor(String newColor){
        color=newColor;
    }
    void setTip(int newTip){
        tip=newTip;
    }
}
public class Normal1 {
    public static void main(String[] args) {
        Pen p1=new Pen();
        p1.color="White";
        p1.tip=7;
        p1.setColor("white2");
        p1.setTip(11);
        System.out.println(p1.color);
        System.out.println(p1.tip);
        Pen p2= new Pen();
        p2.setColor("black");
        p2.setTip(5);
        System.out.println(p2.color);
        System.out.print(p2.tip);
    }
}
