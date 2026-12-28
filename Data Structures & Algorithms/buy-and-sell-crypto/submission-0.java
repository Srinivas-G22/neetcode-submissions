class Solution {
    public int maxProfit(int[] prices) {
        int mn = prices[0];
        int mxprofit = 0;
        int profit = 0;
        for(int i = 0;i<prices.length;i++){
            profit = prices[i] - mn;
            mxprofit = Math.max(mxprofit,profit);
            mn = Math.min(mn,prices[i]);
        }
        return mxprofit;
    }
}