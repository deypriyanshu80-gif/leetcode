class Solution {
    public long minimumTime(int[] time, int totalTrips) {
        long low=1;
        long high = 0;
        for (int i = 0; i < time.length; i++) {
            high = Math.max(time[i], high);
        }
        high *= totalTrips;
        long ans=high;
        while(low<=high)
        {
            long mid=(low+(high-low)/2);
            if(isValid(time,totalTrips,mid))
            {
                
                low=mid+1;
     
            }
            else
            {
                ans=mid;
                high=mid-1;
            }
        }
        return ans;

    }
boolean isValid(int time[],int totalTrips,long mid)
{
    long total=0;
    for(int i=0;i<time.length;i++)
    {
        if(time[i]<=mid)
        {
            total+=mid/time[i];
        }
    }
    if(total<totalTrips)
    return true;
    return false;
}
}