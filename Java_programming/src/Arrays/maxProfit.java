package Arrays;

public class maxProfit {
    public static int findMaxProfit(int[] stocks){
        int n= stocks.length;
        int buyPrice=stocks[0];
        int profit=0;
        int maxProfit=Integer.MIN_VALUE;
        for (int i = 1; i < n; i++) {
            if (buyPrice<stocks[i]){
                profit=stocks[i]-buyPrice;
                maxProfit=Math.max(maxProfit,profit);
            }
            else
                buyPrice=stocks[i];
        }
        return maxProfit;
    }
    public static void main(String[] args) {
        int[] stocks={7,1,5,3,6,4};
        int mxprof=findMaxProfit(stocks);
        System.out.println(mxprof);
    }
}