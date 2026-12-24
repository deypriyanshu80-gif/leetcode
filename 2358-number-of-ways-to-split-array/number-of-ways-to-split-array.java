class Solution {
    public int waysToSplitArray(int[] nums) {
        int n=nums.length;
        long prefix[]=new long[n+1];
         for(int i=0;i<n;i++)
        {
            prefix[i+1]=prefix[i]+nums[i];
        }
        //prefix=[0,10,14,6,13] 10>13-10 +1;14>13-14 +2;6!>13-6;13....2
        //prefix=[0,2,5,6,6]->2>6-5;5>6-6;6!>6...2
        int count=0;
        for(int i=1;i<n+1;i++)
        {if(i!=n)
         {   if(prefix[i]>=(prefix[n]-prefix[i]))
            count++;
         }
        }
       return count;

    }
}