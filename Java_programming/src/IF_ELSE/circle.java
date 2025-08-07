// give the coordinates(x,y) of a center of a circle and its radius, write a program which will determine whether a pointer lies inside the circle., on the circle or outside the circle.

package IF_ELSE;
import java.util.Scanner;
public class circle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double x=0,y=0, radius=5;
        System.out.print("Enter point x1 : ");
        double x1=input.nextDouble();
        System.out.print("Enter point y1 ");
        double y1=input.nextDouble();

        // distance between center of the circle(o) from your pointer(A).
        // distance squ(OA) = sq(x-x1)+squ(y-y1);
        double dis=Math.sqrt(Math.pow((x-x1),2)+Math.pow((y-y1),2));

        if(dis==radius){
            System.out.println("your point is on the circle( circumference ). ");
        } else if (dis<radius) {
            System.out.println("your point is inside the circle. ");
        }
        else System.out.println("your point is out side of circle");
    }
}
