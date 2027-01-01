class Solution {
    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);
        long ans=0;
        long curr=0;
        int left=0;
        for(int r=0;r<nums.length;r++)
        {
            curr+=nums[r];
            while((long)nums[r]*(r-left+1)-curr>k)
            {
                curr-=nums[left];
                left++;
            }
            if((long)nums[r]*(r-left+1)-curr<=k)
            {
                ans=Math.max(ans,r-left+1);
            }
        }
        return (int)ans;
    }
}