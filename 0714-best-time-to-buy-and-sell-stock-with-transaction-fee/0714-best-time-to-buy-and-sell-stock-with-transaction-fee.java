class Solution {
    public int maxProfit(int[] prices, int fee) {
        int aheadNotBuy , aheadBuy , curBuy , curNotBuy;
        aheadNotBuy = aheadBuy = 0;

        for(int i = prices.length - 1 ; i>=0 ; i--) {
            curNotBuy = Math.max(prices[i] + aheadBuy - fee , aheadNotBuy);
            
            curBuy = Math.max(-prices[i] + aheadNotBuy , aheadBuy);

            aheadBuy = curBuy;
            aheadNotBuy = curNotBuy;
        }

        return aheadBuy;
    }
}