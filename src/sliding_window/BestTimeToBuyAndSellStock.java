package sliding_window;

/**
 * 1. BEST TIME TO BUY AND SELL STOCK
 */
public class BestTimeToBuyAndSellStock {

    // BASIC: check every buy/sell pair -> O(n^2) time
    public int maxProfitBasic(int[] prices) {
        int maxProfit = 0;
        for (int i = 0; i < prices.length; i++) {
            for (int j = i + 1; j < prices.length; j++) {
                maxProfit = Math.max(maxProfit, prices[j] - prices[i]);
            }
        }
        return maxProfit;
    }

    // ADVANCED: track min price seen so far in a single pass, but recompute profit with extra variable -> O(n) time
    public int maxProfitAdvanced(int[] prices) {
        if (prices.length == 0) return 0;
        int minPriceSoFar = prices[0];
        int maxProfit = 0;
        for (int i = 1; i < prices.length; i++) {
            int profitIfSoldToday = prices[i] - minPriceSoFar;
            maxProfit = Math.max(maxProfit, profitIfSoldToday);
            minPriceSoFar = Math.min(minPriceSoFar, prices[i]);
        }
        return maxProfit;
    }

    // OPTIMAL: sliding window with left=buy pointer, right=sell pointer -> O(n) time, O(1) space
    public int maxProfitOptimal(int[] prices) {
        int left = 0, right = 1; // left = buy day, right = sell day
        int maxProfit = 0;
        while (right < prices.length) {
            if (prices[left] < prices[right]) {
                // profitable window, check if it's the best so far
                maxProfit = Math.max(maxProfit, prices[right] - prices[left]);
            } else {
                // found a new lower buy price, reset window start
                left = right;
            }
            right++;
        }
        return maxProfit;
    }
}
