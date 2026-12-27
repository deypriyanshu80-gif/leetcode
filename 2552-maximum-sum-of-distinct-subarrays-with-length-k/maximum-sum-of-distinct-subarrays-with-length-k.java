class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
       long sum=0;
       int left=0;
       long max=0;
       HashMap<Integer,Integer>map=new HashMap<>();
      //brute force
    //    for(int right=0;right<nums.length;right++)
    //    {
    //     sum+=nums[right];
    //     if(right-left+1==k)
    //     {int j=left;
    //      HashMap<Integer,Integer>map=new HashMap<>();
    //         while(j<=right)
    //         {
    //             map.put(nums[j],map.getOrDefault(nums[j],0)+1);
    //             j++;

    //         }
    //         boolean dup=false;
    //         for(int count:map.values())
    //         {
    //             if(count>1)
    //             {
    //                 dup=true;
    //                 break;
    //             }
    //         }
    //         if(!dup)
    //         {
    //             max=Math.max(sum,max);
    //         }
    //         sum=sum-nums[left];
    //         left++;
    //         }
    //    } 
    //    return max;
    for(int right=0;right<nums.length;right++)
    {
        sum+=nums[right];
        map.put(nums[right],map.getOrDefault(nums[right],0)+1);
        if(right-left+1==k)
        {
            if(map.size()==k)
            {
                max=Math.max(max,sum);
            }
            int reduce=map.get(nums[left])-1;
            if(reduce==0)
            {
                map.remove(nums[left]);

            }
            else
            {
                map.put(nums[left],reduce);
            }
            sum-=nums[left];
            left++;
        }
    }
    return max;
    }
}