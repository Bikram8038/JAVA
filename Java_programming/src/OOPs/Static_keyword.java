package OOPs;

public class Static_keyword {
    public static class Newclass {
        String name;
        int roll;
        static int NoStudent; // create a static variable
        // when you create static variable then create an extra outside box , this box have not to every object
        // but all objects can access this box.
        // here in an object have two box name and roll but they have not NoStudent box.
        // here you may have change value of NoStudent box.

        public Newclass(String name, int roll) { //constructor
            this.name = name;
            this.roll = roll;
            NoStudent++; // for increment value when create a new object;
        }
        public Newclass(){}
    }

    public static void main(String[] args) {
        System.out.println(Newclass.NoStudent); // no of student 1;

        Newclass s1= new Newclass("bikram",10);
        System.out.println(s1.NoStudent); // no of student 1;

        Newclass s2= new Newclass("bikram",10 );
        System.out.println(s2.NoStudent); // no of student 2;

        Newclass s3= new Newclass("bikram",10 );
        System.out.println(s3.NoStudent); // no of student 3;
        System.out.println(s3.NoStudent); // no of student 3;

    }
}
