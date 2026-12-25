class Solution {
    public int[] vowelStrings(String[] words, int[][] queries) {
       int n=words.length;
       int prefix[]=new int[n+1];
       for(int i=0;i<n;i++)
       {
        if(isValid(words[i].charAt(0),words[i].charAt(words[i].length()-1)))
        {
            prefix[i+1]=1+prefix[i];
        }
        else
        {
            prefix[i+1]=prefix[i];
        }
       }
       //prefix=[0 1 1 2 3 4]
        int m=queries.length;
        int ans[]=new int[m];
        for(int i=0;i<m;i++)
        {
            ans[i]=prefix[queries[i][1]+1]-prefix[queries[i][0]];
        }
        return ans;

    }
    boolean isValid(char c, char b)
    {
    
        if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u')
        {
            if(b=='a'||b=='e'||b=='i'||b=='o'||b=='u')
            {
                return true;
            }
        }
        return false;
    }
}