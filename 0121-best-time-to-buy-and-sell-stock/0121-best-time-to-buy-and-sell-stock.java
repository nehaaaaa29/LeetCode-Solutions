class Solution {
    public int maxProfit(int[] prices) {
        int Buy=Integer.MAX_VALUE;
        int maxprofit=0;
        for(int i=0;i<prices.length;i++){
            if(prices[i]>Buy){
                int profit=prices[i]-Buy;
                maxprofit=Math.max(profit,maxprofit);
            }
            else{
                Buy=prices[i];
            }
        }
        return maxprofit;
    }
}