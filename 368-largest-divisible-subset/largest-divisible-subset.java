class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {
        ArrayList<Integer>k=new ArrayList<>();
        int n=nums.length;
        int []dp=new int[n];
        int parent[]=new int[n];
        for(int i=0;i<n;i++)
        {
            parent[i]=i;
        }
        int lastIndex=0;
        int max=1;
        Arrays.fill(dp,1);
        Arrays.sort(nums);
        for(int i=0;i<n;i++)
        {
            for(int prev=0;prev<i;prev++)
            {
                if(checker(nums[prev],nums[i])&&dp[prev]+1>dp[i])
                {
                    dp[i]=dp[prev]+1;
                    parent[i]=prev;
                }
            }
        if(dp[i]>max)
        {
            max=dp[i];
            lastIndex=i;
        }
        }
        int curr=lastIndex;
        while(parent[curr]!=curr)
        {
            k.add(nums[curr]);
            curr=parent[curr];
        }
        k.add(nums[curr]);
        Collections.reverse(k);
        return k;
    }
    boolean checker(int x, int y)
    {
        return y%x==0;
    }
}