class Solution {
    public int maxProfit(int[] prices) {
        if(prices.length<=1){
            return 0;
        }
       int minPrice=prices[0];
       int maxProfit=Integer.MIN_VALUE;
       for(int i=1;i<prices.length;i++){
        minPrice=Math.min(minPrice,prices[i]);
        int amount=prices[i]-minPrice;
        maxProfit=Math.max(maxProfit,amount);
       } 
       return maxProfit;
    }
}