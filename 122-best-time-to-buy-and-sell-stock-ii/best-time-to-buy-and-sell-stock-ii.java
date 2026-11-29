class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        Integer dp[][]=new Integer[n][2];
        int ans= solve(0,dp,1,prices,n);
        return ans;
    }
    int solve(int idx,Integer [][]dp,int canBuy,int []prices,int n)
    {
        if(idx>=n)
        {
            return 0;
        }
        if(dp[idx][canBuy]!=null)
        return dp[idx][canBuy];
        int profit=0;
        if(canBuy==1)
        {

            int buy=-prices[idx]+solve(idx+1,dp,0,prices,n);
            int skip=solve(idx+1,dp,1,prices,n);
            profit=Math.max(buy,skip);
        }
        else{
            int sell=prices[idx]+solve(idx+1,dp,1,prices,n);
            int hold=solve(idx+1,dp,0,prices,n);
            profit=Math.max(sell,hold);
        }
        return dp[idx][canBuy]=profit;
    }
}