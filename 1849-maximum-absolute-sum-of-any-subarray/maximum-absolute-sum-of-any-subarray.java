class Solution {
    public int maxAbsoluteSum(int[] nums) {
      int globmax=nums[0];
      int globmin=nums[0];
      int res=0;
      int currmax=nums[0];
      int currmin=nums[0];
      for(int i=1;i<nums.length;i++)
      {
        currmax=Math.max(nums[i],currmax+nums[i]);
        currmin=Math.min(nums[i],currmin+nums[i]);
        globmax=Math.max(currmax,globmax);
        globmin=Math.min(currmin,globmin);
      }  
      res=Math.max(globmax,Math.abs(globmin));
      return res;
    }
}