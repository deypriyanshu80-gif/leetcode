class Solution {
    public boolean canPartition(int[] nums) {
      int sum=0;
      int n=nums.length;
      for(int i=0;i<n;i++)
      {
        sum+=nums[i];
      }
      
      int dp[][]=new int[n][sum/2+1];
    for(int []row:dp)                            //filling dp with -1
    {
        Arrays.fill(row,-1);
    }
      if(sum%2!=0)
      return false;
      return check(n,nums,dp,sum/2,n-1)==1;
    }
    int check(int n,int []nums, int [][]dp,int target,int idx)
    {
        if(target==0)
        return 1;
        if(idx==0)
        return nums[0]==target?1:0;
        if(dp[idx][target]!=-1)
        return dp[idx][target];
        int notpick=check(n,nums,dp,target,idx-1);
        int pick=0;
        if(nums[idx]<=target)
        {
            pick=check(n,nums,dp,target-nums[idx],idx-1);
        }
        return dp[idx][target]=pick|notpick;
    }
}