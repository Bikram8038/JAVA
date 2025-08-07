// Access Modifier
// 1. default => access same package ( only this folder)
// 2. public => access all package
// 3. private => access same class (only this file)
// 4. protected => access same package or other package's subclass can access

package OOPs;
import Codes.Students;  // import file location

class Account{
    int slNo;
    public String name;
    protected String email;
    private int password;

    public int getpass(){
        return this.password;
    }
    public void setpass(int password){
        this.password=password;
    }
}
public class file_Object_access {

    public static void main(String[] args) {
       Account ac1=new Account();
       ac1.slNo=1; System.out.println(ac1.slNo);
       ac1.name="Bikram pal"; System.out.println(ac1.name);
       ac1.email="bikram8038@gmail.com";System.out.println(ac1.email);
       ac1.setpass(12121);
       System.out.println(ac1.getpass());


        Students s1= new Students();  // use Student class to create an object
        s1.name="Bikram pal";
 //        s1.roll=72;
        s1.per=82.0;
        System.out.println(s1.name);
 //        System.out.println(s1.roll);
        System.out.println(s1.per);
        System.out.println();
    }
}
