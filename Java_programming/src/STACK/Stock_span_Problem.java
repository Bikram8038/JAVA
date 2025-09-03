package STACK;

import java.util.Stack;

public class Stock_span_Problem {
    public static void stockSpan(int[] stock, int[] span){
        Stack<Integer> s=new Stack<>();
        span[0]=1;
        s.push(0);
        for (int i = 0; i < stock.length; i++) {
            int currPrice=stock[1];
            while (!s.isEmpty() && currPrice> stock[s.peek()]){
                s.pop();
            }
            if(s.isEmpty()){
                span[i]=i+1;
            }
            else {
                int prevHigh=s.peek();
                span[i]=i-prevHigh;
            }
        }
    }
    public static void main(String[] args) {
        int stocks[]={100,80,60,70,60,85,100};
        int span[] =new int[stocks.length];
        stockSpan(stocks,span);
        for (int i = 0; i < span.length; i++) {
            System.out.println(span[i]+" ");
        }
    }
}
