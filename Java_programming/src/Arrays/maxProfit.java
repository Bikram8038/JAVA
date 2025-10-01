package Arrays;

public class maxProfit {
    public static int findMaxProfit(int[] stocks){
        int n= stocks.length;
        int buyPrice=Integer.MAX_VALUE;
        int maxProfit=0;
        for (int i = 0; i < n; i++) {
            if (buyPrice<stocks[i]){
                int profit=stocks[i]-buyPrice;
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