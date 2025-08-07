package OOPs;

public class StudentInfo {
    public static class Student{ // create a new class
        String name;
        int roll;
        double per;
    }

    public static void main(String[] args) {
        //method 1
        Student x=new Student(); // create an Object
        x.name="Bikram pal";
        x.roll=121;
        x.per=82.8;
        System.out.println(x.name);
        System.out.println(x.roll);
        System.out.println(x.per);

    }
}
