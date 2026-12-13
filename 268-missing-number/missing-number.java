class Solution {
    public int missingNumber(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
      
        
        HashMap<Integer,Integer>x=new HashMap<>();
     for(int i=0;i<=n;i++)
     {
       x.put(i,0);
     }
     for(int i=0;i<n;i++)
     {
        x.put(nums[i],x.getOrDefault(nums[i],0)+1);
        
     }
     for(int i=0;i<=n;i++)
     {
        if(x.get(i)==0)
        return i;
     }
     return -1;
    }
}