package BackTracking;

public class subSets {
    public static void printSub(String str,int i,String newStr) {
        if(i==str.length()){
            if(newStr.isEmpty()){
                System.out.print(" Null");
            }
            else
                System.out.print(" "+newStr);
            return;
        }
        printSub(str,i+1,newStr+str.charAt(i));
        printSub(str,i+1,newStr);
    }
    public static void main(String[] args) {
        String str="ABC";
        printSub(str,0,"");
    }
}
