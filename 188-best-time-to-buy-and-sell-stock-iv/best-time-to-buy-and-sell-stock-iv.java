class Solution {
    public int maxProfit(int k, int[] prices) {
        int n=prices.length;
        Integer [][][]dp=new Integer[n][2][k+1];
        if(k>=n/2)
        k=n/2;
        int ans=solve(n, prices, dp,1, k,0);
        return ans;
    }
    int solve(int n, int []prices, Integer [][][]dp, int canBuy, int cap,int idx)
    {
        if(cap==0||idx>=n)
        return 0;
        if(dp[idx][canBuy][cap]!=null)
        return  dp[idx][canBuy][cap];
        int profit=0;
        if(canBuy==1)
        {
            int buy=-prices[idx]+solve(n,prices,dp,0,cap,idx+1);
            int skip=solve(n,prices,dp,1,cap,idx+1);
            profit=Math.max(buy,skip);
        }
        else{
            int sell=prices[idx]+solve(n,prices,dp,1,cap-1,idx+1);
            int hold=solve(n,prices,dp,0,cap,idx+1);
            profit=Math.max(sell,hold);
        }
        return dp[idx][canBuy][cap]=profit;
    }
}