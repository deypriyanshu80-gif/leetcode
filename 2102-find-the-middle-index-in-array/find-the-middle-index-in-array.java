class Solution {
    public int findMiddleIndex(int[] nums) {
        int n=nums.length;
        int prefix[]=new int[n+1];
         for(int i=0;i<n;i++)
        {
            prefix[i+1]=prefix[i]+nums[i];
        
        }
        for(int i=1;i<n+1;i++)
        {
            if(prefix[i-1]==(prefix[n]-prefix[i]))
            {
                return i-1;
            }
           
        }
         return -1;
}
}