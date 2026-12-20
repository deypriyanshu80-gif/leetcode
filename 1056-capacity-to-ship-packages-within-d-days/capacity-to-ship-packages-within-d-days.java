class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low=0;
        int high=0;
        //[max(arr),sum(arr)]
        for(int w:weights)
        {
            low=Math.max(low,w);
            high+=w;
        }
        int ans=high;
        while(low<=high)
        {
            int mid=low+(high-low)/2;
            if(isValid(weights,days,mid))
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
boolean isValid(int weights[],int days,int mid)
{
    int total=0;
    int d=1; 
//Trace the loop with d = 0:
//i = 0 (5): is 0 + 5 > 10? No. So the if block never runs.
//total becomes 5.
//Loop ends.;
    for(int i=0;i<weights.length;i++)
    {
        
        if(total+weights[i]>mid)
        {
            total=0;
            d++;
        }
        total+=weights[i];
    }
    if(d<=days)
    return true;
    return false;
}
}