package OOPs;

public class final_keyword {
    public static class Newclass{
        String name;
        int rno;
        final String collegeName="BIT";  // always fixed , any one can't change this
    }

    public static void main(String[] args) {
        Newclass s1 = new Newclass();
        s1.name = "Bikram";
        s1.rno=72;
        //s1.collegeName="new name";     can't change college name
        System.out.println(s1.name);
        System.out.println(s1.rno);
        System.out.println(s1.collegeName);
    }
}
