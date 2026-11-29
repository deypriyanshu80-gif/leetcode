class Solution {
    public int maxProfit(int[] prices) {
        //cannot buy on the next day of selling , so in sell my idx goes idx+2
        //unlimited trans, so no "cap/k"
        int n=prices.length;
        Integer dp[][]=new Integer[n][2];
        int ans=count(dp,prices,n,0,1);
        return ans;
    }
    int count(Integer[][] dp,int prices[],int n,int idx,int canBuy)
    {
        if(idx>=n)
        return 0;
        if(dp[idx][canBuy]!=null)
        return dp[idx][canBuy];
        int profit=0;
        if(canBuy==1)
        {
            int buy=-prices[idx]+count(dp,prices,n,idx+1,0);
            int skip=count(dp,prices,n,idx+1,1);
            profit=Math.max(buy,skip);
        }
        else{
            int sell=prices[idx]+count(dp,prices,n,idx+2,1);
            int hold=count(dp,prices,n,idx+1,0);
            profit=Math.max(sell,hold);
        }
        return dp[idx][canBuy]=profit;
    }
}