class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
      Set<String>set=new HashSet<>();
      int n=s.length();
      Boolean dp[]=new Boolean[n+1]; 
      for(int i=0;i<wordDict.size();i++)
      {
        set.add(wordDict.get(i));
      } 
      return help(0,s,dp,set);
    }
    boolean help(int i,String s,Boolean []dp,Set<String>set)
    {
        if(i==s.length())
        {
            return dp[i]=true;
        }
        if(dp[i]!=null)
        return dp[i];
        for(int end=i+1;end<=s.length();end++)
        {
            if(set.contains(s.substring(i,end))&&help(end,s,dp,set))
            {
                return dp[i]=true;
            }
        }
        return dp[i]=false;
    }

}