 class Solution {
    public int lastStoneWeightII(int[] stones) {
        int n=stones.length;
        int s=0;
           
        for(int i=0;i<n;i++)
        {
            s+=stones[i];
        }int [][]dp=new int[n][s+1];
        for(int row[]:dp)
        {
            Arrays.fill(row,-1);
        }
     
        return solve(n,stones,dp,n-1,0,s);
    }
    int solve(int n, int stones[],int dp[][],int idx,int curr,int s)
    {
        if(idx<0)
        {
            int s1=s-curr;
            return Math.abs(s1-curr);
        }
        if(dp[idx][curr]!=-1)
        return dp[idx][curr];
        int notpick=solve(n,stones,dp,idx-1,curr,s);
        int pick=solve(n,stones,dp,idx-1,curr+stones[idx],s);
        return dp[idx][curr]=Math.min(notpick,pick);
    }
}