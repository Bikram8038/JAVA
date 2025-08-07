package OOPs;
// constructors => 1. default , 2. parameterized , 3. copy constructor

public class Constructor {
    public static class Newclass{
        String name;
        int rno;
        public void printinfo(){
            System.out.println(this.name);  // this which object are called
            System.out.println(this.rno);
        }

        //  create constructor : need passing arguments to create objects
        public Newclass(String naam, int roll){  // public not mandatory
            name=naam;
            rno=roll;
        }

        //  default constructor : no need passing arguments to create objects
        Newclass(){}

        // copy constructor
        Newclass( Newclass s3){
            this.name=s3.name;
            this.rno=s3.rno;
        }
    }

    public static void main(String[] args) {
        Newclass s1=new Newclass("Bikram", 100); // argument passing mandatory
        s1.name="Bikram1";  //change name
        s1.printinfo();

        Newclass s2= new Newclass(); // don't argument passing mandatory
        s2.name="Bikram2";
        s2.rno=121;
        s2.printinfo();

        Newclass s3= new Newclass(s2);
        s3.printinfo();
    }
}
