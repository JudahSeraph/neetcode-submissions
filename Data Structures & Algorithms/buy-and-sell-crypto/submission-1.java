class Solution {
    public int maxProfit(int[] prices) {
        int maxSoFar = 0;
        int minBuy = prices[0];

        for(int i = 0; i < prices.length - 1; i++){
            minBuy = Math.min(minBuy, prices[i]);
            maxSoFar = Math.max(maxSoFar, prices[i + 1] - minBuy);
        }

        return maxSoFar;
    }
}
