class Solution {
    public int getMaxLen(int[] nums) {
        int pos=0;
        int neg=0;
        int glob=0;
        int n=nums.length;
        for(int i=0;i<n;i++)
        {
            if(nums[i]==0)
            {
                pos=0;
                neg=0;
            }
            else{
                if(nums[i]<0)
                {
                    int temp=neg;
                    neg=pos;
                    pos=temp;
                }
                pos=(pos>0)||(nums[i]>0)?pos+1:0;
                neg=(neg>0)||(nums[i]<0)?neg+1:0;
            }
  glob=Math.max(glob,pos);
        }
return glob;
    }
}