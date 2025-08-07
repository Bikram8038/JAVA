package IF_ELSE;

import java.util.Scanner;

public class areaPerimeter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter length : ");
        int x = input.nextInt();
        System.out.print("Enter breath :");
        int y= input.nextInt();
        int area= x*y;
        int perimeter=2*(x+y);
        System.out.println("Area is : "+area);
        System.out.println("Perimeter is : "+perimeter);
        if(area>perimeter){
            System.out.println(" area is greater than perimeter.");
        }
        else System.out.println(" perimeter is greater than area ");
    }
}
