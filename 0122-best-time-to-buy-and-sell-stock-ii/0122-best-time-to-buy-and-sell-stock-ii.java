class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int st=prices[0];
        int mp=0;
        for(int i=0;i<n;i++){
            if(prices[i]>st){
                mp+=(prices[i]-st);
            }
            st=prices[i];
        }
        return mp;
    }
}