class Solution {
    public int findNumberOfLIS(int[] nums) {
        int n=nums.length;
        int dp[]=new int[n];
        Arrays.fill(dp,1);
        int count[]=new int[n];
        Arrays.fill(count,1);
        int max=1;
        for(int i=0;i<n;i++)
        {
            for(int prev=0;prev<i;prev++)
            {
                if(nums[prev]<nums[i])
                {
                    if(dp[prev]+1>dp[i])
                    {
                        dp[i]=dp[prev]+1;
                        count[i]=count[prev];
                    }
                    else if(dp[prev]+1==dp[i]) //if there is another subsequence of same length
                    {
                        count[i]+=count[prev];//count it too
                    }
                }
            }
            max=Math.max(max,dp[i]);
        }
        int total=0;
        for(int i=0;i<n;i++)
        {
            if(dp[i]==max)
            {
                total+=count[i];
            }
        }
        return total;
    }
}