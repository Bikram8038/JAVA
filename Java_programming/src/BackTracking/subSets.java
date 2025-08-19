package BackTracking;

public class subSets {
    public static void printSub(String str,int i,int n,String newStr) {
        if(i==str.length()){
            System.out.print(" "+newStr);
            return;
        }
        printSub(str,i+1,n,newStr+str.charAt(i));
        printSub(str,i+1,n,newStr);
    }
    public static void main(String[] args) {
        String str="ABC";
        printSub(str,0,str.length(),"");
    }
}
