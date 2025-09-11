// Q: ABC => ABC ACB BAC BCA CAB CBA
package BackTracking;
public class permutation {
    public static void findPermu(String str,String newstr){
        if(str.length()==0){
            System.out.println(newstr);
            return;
        }

        for (int i = 0; i < str.length(); i++) {
            char currChar=str.charAt(i);
            //char remove from str. abcde= ab + dc = abdc
            String NS=str.substring(0,i)+str.substring(i+1);
            findPermu(NS,newstr+currChar);
        }
    }
    public static void main(String[] args) {
        String st = "ABC";
        findPermu(st,"");
    }
}
