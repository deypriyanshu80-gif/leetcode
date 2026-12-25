class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n=nums.length;
        int left=0;
        long s=0;
        long ans = Long.MIN_VALUE;
        for(int right=0;right<n;right++)
        {
            s+=nums[right];
            if(right-left==k)
            {
                s-=nums[left];
                left++;
            }
            if(right-left+1==k)
            {
                ans=Math.max(ans,s);
            }
        }
        return (double)ans/k;

    }
}