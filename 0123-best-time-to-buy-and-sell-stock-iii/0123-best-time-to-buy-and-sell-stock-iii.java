class Solution {
    public int maxProfit(int[] prices) {
        int profit1 =0;

        int profit2 =0;
        int buy1=  Integer.MAX_VALUE;
        int  buy2 = Integer.MAX_VALUE;
        for (int i =0; i<prices.length;i++){
            buy1 = Math.min(buy1,prices[i]);
            profit1 = Math.max(profit1,prices[i] -buy1 );
            buy2 = Math.min(buy2,prices[i]-profit1);
            profit2 = Math.max(profit2,prices[i]-buy2);
        }
        return profit2;
    }
}