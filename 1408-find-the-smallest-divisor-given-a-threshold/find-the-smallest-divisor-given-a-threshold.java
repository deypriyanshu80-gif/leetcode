class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int low=1;
        int high=0;
        for(int x:nums)
        {
            high=Math.max(high,x);
        }
        int ans=high;
        while(low<=high)
        {
            int mid=low+(high-low)/2;
            if(isValid(nums,mid,threshold))
            {
                ans=mid;
                 high=mid-1;
               
            }
            else
            {
                low=mid+1;
            }
        }
        return ans;
    }
    boolean isValid(int nums[],int divisor,int threshold)
    {
        int total=0;
        for(int x:nums)
        {
            total+=((long)x+divisor-1)/divisor;
        }
        if(total>threshold)
        return false;
        return true;
    }
}