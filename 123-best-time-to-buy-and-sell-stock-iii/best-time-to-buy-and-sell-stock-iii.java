class Solution {
    public int maxProfit(int[] prices) {
        //at most 2 transaactions , so cap is to be set at 2 strictly
        int n=prices.length;
        Integer [][][]dp=new Integer[n][2][3];    //k=2,,k+1=3,[n][canBuy][cap+1||k+1]
        int ans=solve(0,dp,prices,1,2,n);
        return ans;
    }
    int solve(int idx,Integer[][][]dp,int []prices,int canBuy,int cap,int n)
    {
    if(idx>=n||cap==0)
    return 0;
    if(dp[idx][canBuy][cap]!=null)
    return dp[idx][canBuy][cap];
    int profit=0;
    if(canBuy==1)
    {
        int buy=-prices[idx]+solve(idx+1,dp,prices,0,cap,n);
        int skip=solve(idx+1,dp,prices,1,cap,n);
        profit=Math.max(buy,skip);
    }
    else{
        int sell=prices[idx]+solve(idx+1,dp,prices,1,cap-1,n);
        int hold=solve(idx+1,dp,prices,0,cap,n);
        profit=Math.max(sell,hold);
    }
    return dp[idx][canBuy][cap]=profit;
}
}