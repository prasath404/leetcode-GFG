class Solution {
    public int maxProfit(int[] prices) {
        int buy = prices[0];
        int sell = prices[0];
        int maxprofit = 0;
        for(int i=1;i<prices.length;i++){
            if(prices[i]<buy){
                buy = prices[i];
                sell = prices[i];
            }
            if(sell<prices[i]){
                sell = prices[i];
            }
            maxprofit = Math.max(maxprofit,sell-buy);
        }
        return maxprofit;
    }
}