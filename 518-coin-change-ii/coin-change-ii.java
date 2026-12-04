class Solution {
    public int change(int amount, int[] coins) {
        //same as coinschange 1 , but we just count the no. of ways
        int n=coins.length;
        int dp[][]=new int[n][amount+1];
        for(int row[]:dp)
        {
            Arrays.fill(row,-1);
        }
        return helper(amount,n,n-1,coins,dp);
    }
    int helper(int amount,int n,int idx,int []coins,int [][]dp)
    {
        if(amount==0)
        {
            return 1;
        }
        if(idx<0)
        {
            return 0;
        }
        if(dp[idx][amount]!=-1)
        {
            return dp[idx][amount];
        }
        int np=helper(amount,n,idx-1,coins,dp);
        int p=0;
        if(coins[idx]<=amount)
        {
            p=helper(amount-coins[idx],n,idx,coins,dp);
        }
        return dp[idx][amount]=p+np;
    }
}