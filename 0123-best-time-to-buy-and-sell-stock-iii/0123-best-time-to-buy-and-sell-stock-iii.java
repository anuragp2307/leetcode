class Solution {
    public int maxProfit(int[] prices) {
        int buy1 = -prices[0];
        int sell_1 = 0;
        int buy2 = -prices[0];
        int sell_2 = 0;

        for (int i = 1; i < prices.length; i++) {
            int p = prices[i];
            buy1 = Math.max(buy1, -p);
            sell_1 = Math.max(sell_1, buy1 + p);
            buy2 = Math.max(buy2, sell_1 - p);
            sell_2 = Math.max(sell_2, buy2 + p);
        }
        return sell_2;
    }
}