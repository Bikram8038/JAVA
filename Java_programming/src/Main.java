import java.lang.*;
import java.util.concurrent.SubmissionPublisher;
class Access{
    String acc;
    int password;
    Access(){
        System.out.println(password);
    }
        Access(int n){
           password=n;
            System.out.println(password);
        }
        Access(String name){
            acc=name;
            System.out.println(this.acc);
        }

}
public class Main {
    public static void main(String[] args) {
        Access ac1=new Access(100);
        Access ac2= new Access("nmn");

    }
}