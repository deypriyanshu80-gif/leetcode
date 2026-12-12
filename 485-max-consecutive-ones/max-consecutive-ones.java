class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int n=nums.length;
        int max=0;
        for(int i=0;i<n;i++)
        {
            int count=0;
            if(nums[i]==1)
            {
                while(i<n&&nums[i]==1)
                {
                    count++;
                    i++;

                }
            }
        max=Math.max(max,count);
        }
        return max;
    }
}