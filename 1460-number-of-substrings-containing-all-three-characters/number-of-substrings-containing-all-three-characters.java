class Solution {
    public int numberOfSubstrings(String s) {
        HashMap<Character,Integer>map=new HashMap<>();
        int left=0;
        int c=0;
        int total=0;
        for(int r=0;r<s.length();r++)
        {
           map.put(s.charAt(r),map.getOrDefault(s.charAt(r),0)+1);
            while(map.size()==3)
            {
            
                int red=map.get(s.charAt(left))-1;
                if(red==0)
                {
                    map.remove(s.charAt(left));
                    }
                else
                {
                    map.put(s.charAt(left),red);
                }
                left++;
            } 
              total+=left;
    }
    return total;
    }
}