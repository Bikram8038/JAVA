import java.lang.*;

public class Main {
    public static void findProfit(int[] prices,int n){
        int j=0;
        while (j!=n){
            int temp=prices[prices.length-1];
            for (int i =prices.length-1; i >0; i--) {
                prices[i]=prices[i-1];
            }
            prices[0]=temp;
            j++;
        }
    }
    public static void main(String[] args){
        int[] prices={7,1,5,3,6,4};
        findProfit(prices,3);
        for (int i = 0; i < prices.length; i++) {
            System.out.println(prices[i]);
        }

    }
}