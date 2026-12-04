class Solution {            //NO. OF WAYS
    public int findTargetSumWays(int[] nums, int target) {
        int n=nums.length;
        int s=0;
        for(int i=0;i<n;i++)
        {
            s=s+nums[i];
        }
        int dp[][]=new int[n][2*s+1];
        for(int row[]:dp)
        {
            Arrays.fill(row,-1);
        }
        return helper(n,nums,dp,0,target,n-1,s);
    }
    int helper(int n,int []nums, int [][]dp,int curr, int target,int idx,int s)
    {
       
        if(idx<0)
        return (target==curr)?1:0;
        if(dp[idx][s+curr]!=-1)
        return dp[idx][s+curr];
    
        int p1=helper(n,nums,dp,curr-nums[idx],target,idx-1,s);
        
           int p2=helper(n,nums,dp,curr+nums[idx],target,idx-1,s);
      
        return dp[idx][s+curr]=p1+p2;
    }
}