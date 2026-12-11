class Solution {
    public boolean isMatch(String s, String p) {
        int n=s.length();
        int m=p.length();
    
        Boolean k[][]=new Boolean[n][m];
        return crack(n-1,m-1,s,p,k);
    }
    boolean crack(int i,int j,String s,String t,Boolean k[][])
    {
        if(i<0&&j<0)
        return true;
        if(j<0&&i>=0)
        return false;
        if(i<0&&j>=0)
        {
            for(int h=0;h<=j;h++)
            {
                if(t.charAt(h)!='*')
                return false;
            }
        return true;
        }
        if(k[i][j]!=null)
        return k[i][j];
       
        if(s.charAt(i)==t.charAt(j)||t.charAt(j)=='?')
        {
            
            return k[i][j]=crack(i-1,j-1,s,t,k);
        }
        if(t.charAt(j)=='*')
        {
            return k[i][j]=crack(i-1,j,s,t,k)||crack(i,j-1,s,t,k);
        }
        return k[i][j]=false;
    }
}