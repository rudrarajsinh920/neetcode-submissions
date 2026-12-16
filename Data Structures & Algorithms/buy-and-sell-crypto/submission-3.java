class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int max_profit = 0;
        int l = 0, r = 1;

        while (r < n) {
            if (prices[l] < prices[r]) {
                int profit = prices[r] - prices[l];
                max_profit = Math.max(max_profit, profit);
            } else {
                l = r;
            }
            r++;
        }
            return max_profit;
    }
}
