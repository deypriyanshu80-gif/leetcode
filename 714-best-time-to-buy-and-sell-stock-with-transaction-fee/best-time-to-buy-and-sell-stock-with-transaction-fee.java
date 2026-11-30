class Solution {
    public int maxProfit(int[] prices, int fee) {
        int n=prices.length;
        Integer dp[][]=new Integer[n][2];
        int ans=solve(n,prices,dp,0,1,fee);
        return ans;
    }
    int solve(int n, int []prices, Integer[][] dp,int idx,int canBuy,int fee)
    {
        if(idx>=n)
        return 0;
        if(dp[idx][canBuy]!=null)
        return dp[idx][canBuy];
        int profit=0;
        if(canBuy==1)
        {
            int buy=-prices[idx]+solve(n,prices,dp,idx+1,0,fee);
            int skip=solve(n,prices,dp,idx+1,1,fee);
            profit=Math.max(buy,skip);
        }
        else{
            int sell=prices[idx]-fee+solve(n,prices,dp,idx+1,1,fee);
            int hold=solve(n,prices,dp,idx+1,0,fee);
            profit=Math.max(sell,hold);
        }
        return dp[idx][canBuy]=profit;
    }
}