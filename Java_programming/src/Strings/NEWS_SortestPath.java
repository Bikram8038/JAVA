package Strings;

import java.util.Scanner;

public class NEWS_SortestPath {
    public static void findPath(String str){
        int x=0,y=0;
        for (int i = 0; i < str.length(); i++) {
            if(str.charAt(i)=='E'){
                x++;
            }
            else if (str.charAt(i)=='W') {
                x--;
            }
            else if (str.charAt(i)=='N') {
                y++;
            }else if (str.charAt(i)=='S') {
                y--;
            }
            else{
                System.out.println(" Wrong Direction !!");
                return;
            }
        }
        System.out.println("Stoping point : ( "+x+","+y+" )");
        double n=Math.sqrt(Math.pow(x,2) + Math.pow(y,2));
        System.out.println("Sortest path starting to destine : "+n);
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter your direction ( NEWS ) : ");
        String str=input.next();
        findPath(str);
    }
}
