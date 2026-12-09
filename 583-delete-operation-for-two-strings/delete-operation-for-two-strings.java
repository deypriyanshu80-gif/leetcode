class Solution {
    public int minDistance(String word1, String word2) {
        int n=word1.length();
        int m=word2.length();
        int dp[][]=new int[n][m];
        for(int row[]:dp){
            Arrays.fill(row,-1);
        }
        int ans=helper(word1,word2,n-1,m-1,dp);
        return (n-ans)+(m-ans);
    }
    int helper(String word1,String word2,int i,int j,int [][]dp)
    {
        if(i<0||j<0)
        return 0;
        if(dp[i][j]!=-1)
        return dp[i][j];
        if(word1.charAt(i)==word2.charAt(j))
        {
            return 1+helper(word1,word2,i-1,j-1,dp);
        }
        int f=helper(word1,word2,i-1,j,dp);
        int s=helper(word1,word2,i,j-1,dp);
        return dp[i][j]=Math.max(f,s);
    }
}