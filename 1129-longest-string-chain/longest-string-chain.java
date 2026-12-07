class Solution {
    public int longestStrChain(String[] words) {
        int n=words.length;
        int dp[]=new int[n];
        Arrays.sort(words,(a,b)->a.length()-b.length());
        Arrays.fill(dp,1);
        int max=1;
        for(int i=0;i<n;i++)
        {
            for(int prev=0;prev<i;prev++)
            {
                if(checker(words[prev],words[i])&&dp[prev]+1>dp[i])
                {
                    dp[i]=dp[prev]+1;
                }
            }
            max=Math.max(max,dp[i]);
        }
        return max;
    }
    boolean checker(String s,String b)
    {
        if(s.length()+1!=b.length())
        return false;
        int i=0;
        int j=0;
        while(i<s.length()&&j<b.length())
        {
            if(s.charAt(i)==b.charAt(j))
            {
                i++;
            }
            j++;
        }
        
        return i==s.length();
    }
}