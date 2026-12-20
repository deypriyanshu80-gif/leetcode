class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int n=bloomDay.length;
        if((long)m*k>n)
        {
            return -1;
        }
        int low=1;
        int high=0;
        for(int i=0;i<n;i++)
        {
            high=Math.max(high,bloomDay[i]);
        }
        int ans=high;
        while(low<=high)
        {
            int mid=low+(high-low)/2;
            if(isvalid(bloomDay,m,k,mid))
            {
                 ans=mid;
                high=mid-1;
            }
            else
            low=mid+1;
        }
        return ans;
    }
    boolean isvalid(int bloomDay[],int m,int k,int mid)
    {
        int total=0;
        int c=0;
            for(int j=0;j<bloomDay.length;j++)
            {
                if(j==0&&(bloomDay[j]<=mid))
                {
                    c++;
                    if(c==k)
                    {
                        c=0;
                        total++;
                        
                    }
                }
                else if((bloomDay[j]<=mid)&&bloomDay[j-1]>mid)
                {

                   c=0;
                   c++;
                    if(c==k)
                    {
                        c=0;
                        total++;
                        
                    }
                }
                else if(bloomDay[j]<=mid)
               { c++;
                if(c==k)
                {
                    c=0;
                    total++;
                    
                }
               }
            }

        
        if(total>=m)
        return true;
        return false;
    }
}