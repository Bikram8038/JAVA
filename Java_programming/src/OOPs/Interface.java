package OOPs;

interface ChessPlayer{
    void moves();
}

class Queen implements ChessPlayer{
    public void moves(){
        System.out.println("Up, Down,Left , Right ,Diagonal (All 4 corners ) ");
    }
}

class Rooks implements ChessPlayer{
    public void moves(){
        System.out.println("Up, Down,Left , Right ");
    }
}
class King implements ChessPlayer{
    public void moves(){
        System.out.println("Up, Down,Left , Right, Diagonal 1 step");
    }
}
public class Interface {
    public static void main(String[] args) {
        King k1=new King();
        k1.moves();
    }
}
