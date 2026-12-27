class Solution {
    public int minSwaps(int[] nums) {
        //window length=total number of 1s
        //no of 0s in the window=no of swaps
        int n=nums.length;
        int k=0;
        for(int i=0;i<n;i++)
        {
            if(nums[i]==1)
            k++;
        }
        if(k==0)
        return 0;
        //k=3
        int minswap=Integer.MAX_VALUE;
        int left=0;
        int swap=0;
        for(int right=0;right<n+k-1;right++)
        {
            if(nums[right%n]==0)
            swap++;
            if(right-left+1==k)
            {
                
                minswap=Math.min(swap,minswap);
                if(nums[left%n]==0)
                {
                    swap=swap-1;
                }
                left++;
            }
        }
        return minswap;
    }
}