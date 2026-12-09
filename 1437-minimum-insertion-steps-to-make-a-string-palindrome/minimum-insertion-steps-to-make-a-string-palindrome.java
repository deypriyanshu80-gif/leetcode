class Solution {
    public int minInsertions(String s) {
        //string length-longest palindromic subsequence
        int n=s.length();
        int dp[][]=new int[n][n];
        for(int row[]:dp)
        {
            Arrays.fill(row,-1);
        }
        String s1="";
        for(int i=0;i<n;i++)
        {
            s1+=s.charAt(n-1-i);
        }
        int ans=help(s,s1,n-1,n-1,dp);
        return n-ans;
    }
    int help(String s,String s1,int i,int j,int [][]dp)
    {
        if(i<0||j<0)
        return 0;
        if(dp[i][j]!=-1)
        return dp[i][j];
        if(s.charAt(i)==s1.charAt(j))
        {
            return 1+help(s,s1,i-1,j-1,dp);
        }
        int first=help(s,s1,i-1,j,dp);
        int sec=help(s,s1,i,j-1,dp);
        return dp[i][j]=Math.max(first,sec);
    }
}