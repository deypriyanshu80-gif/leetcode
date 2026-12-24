class Solution {
    public int pivotIndex(int[] nums) {
        int n=nums.length;
        int prefix[]=new int[n+1];
        for(int i=0;i<n;i++)
        {
            prefix[i+1]=prefix[i]+nums[i];
        }
        //prefix=[0,1,8,11,17,22,28]
        //index=4->(prefix[i-1]==prefix[n]-prefix[i])
        for(int i=1;i<n+1;i++)
        {
            if(prefix[i-1]==(prefix[n]-prefix[i]))
            return i-1;
        }
        return -1;
    }
}