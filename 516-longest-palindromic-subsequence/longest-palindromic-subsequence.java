class Solution {
    public int longestPalindromeSubseq(String s) {
        int n=s.length();
        String s1="";
        for(int i=0;i<n;i++)
        {
            s1+=s.charAt(n-i-1);
        }
        int dp[][]=new int[n][n];
        for(int row[]:dp)
        {
            Arrays.fill(row,-1);
        }
        return helper(n-1,n-1,dp,s,s1);
    }
    int helper(int i,int j, int [][]dp,String s,String s1)
    {
        if(i<0||j<0)
        {
            return 0;
        }
        if(dp[i][j]!=-1)
        return dp[i][j];
        if(s.charAt(i)==s1.charAt(j))
        return dp[i][j]=1+helper(i-1,j-1,dp,s,s1);
        int first=helper(i-1,j,dp,s,s1);
        int sec=helper(i,j-1,dp,s,s1);
        return dp[i][j]=Math.max(first,sec);
    }
}