class Solution {
    public int maxFrequency(int[] nums, int k) {
        int left=0;
        long curr=0;
        int ans=0;
        Arrays.sort(nums);
        for(int r=0;r<nums.length;r++)
        {
             curr+=nums[r];
            while((long)nums[r]*(r-left+1)-curr>k)
            {
                curr-=nums[left];
                left++;
            }
            if((long)nums[r]*(r-left+1)-curr<=k)
            ans=Math.max(ans,(r-left+1));
        }
        return ans;
    }
}