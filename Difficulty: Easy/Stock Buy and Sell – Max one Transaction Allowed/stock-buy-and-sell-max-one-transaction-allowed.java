class Solution {
	public int maxProfit(int[] prices) {
		// Code here
		int maxProfit = 0;
		int minPrice = prices[0];
		
		for (int i = 0; i < prices.length; i++) {
			
			if (prices[i] < minPrice) {
				minPrice = prices[i];
			}
			
			int currProfit = prices[i] - minPrice;
			
			maxProfit = Math.max(currProfit, maxProfit);
		}
		
		return maxProfit;
	}
}
