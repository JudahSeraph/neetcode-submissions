class Solution {
    public int maxProfit(int[] prices) {
        int max = 0;
        int minBuy = prices[0];

        for(int i  = 0; i < prices.length; i++){
            minBuy = Math.min(prices[i], minBuy);
            max = Math.max(max, prices[i] - minBuy);
        }

        return max;
    }
}
