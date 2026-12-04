class Solution {
    public int coinChange(int[] coins, int amount) {
        int n=coins.length;
        int dp[][]=new int[n][amount+1];
        for(int row[]:dp)
        Arrays.fill(row,-1);
        int ans=helper(coins,dp,amount,n-1,n);
        return (ans>=(int)1e9)?-1:ans;
    }
    int helper(int []coins,int[][] dp,int amount,int idx,int n)
    {   if(amount==0) 
         {
           return 0;
        }
        if(idx<0)
        return (int)1e9;
        
      
        if(dp[idx][amount]!=-1)
        return dp[idx][amount];
        int np=helper(coins,dp,amount,idx-1,n);
        int p=(int)1e9;
        if(coins[idx]<=amount)
        p=1+helper(coins,dp,amount-coins[idx],idx,n);
        return dp[idx][amount]=Math.min(p,np);
    }
    
}