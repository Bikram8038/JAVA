package Codes;
class StudentInfo{
    String name;
    int roll;
    public void printInfo(){
        System.out.println(name);
        System.out.println(roll);
    }
}

public class student {
    public static void main(String[] args) {
        StudentInfo s1= new StudentInfo();
        s1.name="Bikram";
        s1.roll=72;
        s1.printInfo();

        StudentInfo s2= new StudentInfo();
        s2.name="Bikram2";
        s2.roll=70;
        s2.printInfo();
    }
}
