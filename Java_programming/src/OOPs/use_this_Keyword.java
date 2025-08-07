package OOPs;

public class use_this_Keyword {
    public static class keyword{
       private int roll;
       String name;

       public void setroll(int roll){
           this.roll=roll;   // here parameter name or arguments name are same , so we use this keyword to separate to each other
       }
    }
    public static void main(String[] args) {
        keyword s= new keyword();
        s.setroll(25);
        System.out.println(s.roll);
    }
}
