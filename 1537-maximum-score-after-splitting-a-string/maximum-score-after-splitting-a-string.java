class Solution {
    public int maxScore(String s) {
        int n=s.length();
        int prefix1[]=new int[n+1];
         int prefix0[]=new int[n+1];

     
        for(int i=0;i<n;i++)
        {
            if(s.charAt(i)=='1')
            {
                prefix1[i+1]=1+prefix1[i];
                prefix0[i+1]=prefix0[i];
            }
            else if(s.charAt(i)=='0')
            {
                prefix0[i+1]=1+prefix0[i];
                prefix1[i+1]=prefix1[i];
            }
        } 
        int max=Integer.MIN_VALUE;
        for(int i=1;i<n+1;i++)
        {if(i==n)
        continue;
        else
            max=Math.max(max,prefix0[i]+prefix1[n]-prefix1[i]);
        }
        return max;
    }
}