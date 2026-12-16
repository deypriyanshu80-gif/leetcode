class Solution {
    public int kConcatenationMaxSum(int[] arr, int k) {
        int n=arr.length;
        int m=n*2;
        int ans[]=new int[m];
        long sum=0;
        
            for(int i=0;i<n;i++)
            {
               sum=sum+arr[i];
            }
 //for k=1 
 long glob=0;
 long curr=0;
 for(int i=0;i<n;i++)
 {
    curr=Math.max(0,curr+arr[i]);
    glob=Math.max(curr,glob);
 }      
        
        for(int i=0;i<m/2;i++)
        {
            ans[i]=arr[i];
        }
        int c=0;
        int MOD = 1_000_000_007;
        for(int i=m/2;i<m;i++)
        {

            ans[i]=arr[c];
            c++;
        }
        long currmax=0;
        long globmax=0;
        
        for(int i=0;i<m;i++)
        {
            currmax=Math.max(0,currmax+ans[i]);
            globmax=Math.max(currmax,globmax);
        }
        
        if(k==1)
        return (int)((glob)%MOD);
        if(k>2&&sum>0)
        {
            return (int)((globmax+sum*(k-2))%MOD); 
        }
        return (int)(globmax%MOD);
    }
}