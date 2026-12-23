class Solution {
    public int maxProfit(int[] prices) {
        int maxSoFar = 0;

        for(int i = 0; i < prices.length - 1; i++){
            for(int j = i + 1; j < prices.length; j++){
                maxSoFar = Math.max(maxSoFar, prices[j] - prices[i]);
            }
        }
        return maxSoFar;
    }
}
