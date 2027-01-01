class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int left=0;
        
        int sum=0;
        for(int i:nums)
        {
            sum+=i;
        }
        if(sum<target)
        return 0;
        int curr=0;
        int ans=Integer.MAX_VALUE;
        for(int r=0;r<nums.length;r++)
        {
             curr+=nums[r];
            while(curr>=target)
            {
                ans=Math.min(ans,r-left+1);
                curr-=nums[left];
                left++;
            }
        }
        return ans;

    }
}