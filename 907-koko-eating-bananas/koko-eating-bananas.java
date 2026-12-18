class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low=1;
        int high=0;
        for(int x:piles)
        {
            high=Math.max(high,x);
        }
        int ans=high;
        while(low<=high)
        {
            int mid=low+(high-low)/2;
            if(isValid(piles,mid,h))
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
    boolean isValid(int []piles,int hours,int h)
    {
        long total=0;
        for(int x:piles)
        {
            total+=((long)x+hours-1)/hours;
        }
        if(total<=h)
        return true;
        return false;
    }
}