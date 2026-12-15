class Solution {
    public void rotate(int[] nums, int k) {
        int n=nums.length;
        int ans[]=new int[n];
        for(int i=0;i<n;i++)
        {
            ans[k%n]=nums[i];
            k++;
        }
        for(int i=0;i<n;i++)
        {
            nums[i]=ans[i];
        }


    }
}