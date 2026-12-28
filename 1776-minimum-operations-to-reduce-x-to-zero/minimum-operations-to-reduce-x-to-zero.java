class Solution {
    public int minOperations(int[] nums, int x) {
        int sum=0;
        for(int i=0;i<nums.length;i++)
        {
            sum+=nums[i];
        }
        int target=sum-x;
        if(target<0)
        return -1;
        if(target==0)
        {
            return nums.length;
        }
        int left=0;
        int curr=0;
        int ans=-1;
        for(int r=0;r<nums.length;r++)
        {
            curr+=nums[r];
            while(curr>target)
            {
                curr-=nums[left];
                left++;
            }
            if(curr==target)
            {
                ans=Math.max(ans,r-left+1);
            }
           
        }
         return ans==-1?-1:nums.length-ans;
    }
}