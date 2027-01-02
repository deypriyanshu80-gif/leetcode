class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int l=0;
        HashMap<Integer,Integer>map=new HashMap<>();
        map.put(0,1);
        int s=0;
        int c=0;
        for(int r=0;r<nums.length;r++)
        {
            s+=nums[r];
            c+=map.getOrDefault(s-goal,0);
            map.put(s,map.getOrDefault(s,0)+1);
        }
        return c;
    }
}