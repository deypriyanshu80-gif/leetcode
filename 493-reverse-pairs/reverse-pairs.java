class Solution {
    public int reversePairs(int[] nums) {
        if(nums.length<2)
        return 0;
        return mergeSort(nums,0,nums.length-1);
    }
    int mergeSort(int []nums,int low,int high)
    {
        if(low>=high)
        return 0;
        int mid=low+(high-low)/2;
        int count=0;
        count+=mergeSort(nums,low,mid);
        count+=mergeSort(nums,mid+1,high);
        count+=countPairs(nums,low,mid,high);
        merge(nums,low,mid,high);
        return count;
    }
    int countPairs(int nums[],int low,int mid,int high)
    {
        int count=0;
       int right=mid+1;
        for(int left=low;left<=mid;left++)
        {
            while(right<=high&&isValidPair(nums[left],nums[right]))
            {
                right++;
            }
            count+=right-(mid+1);
        }
        return count;
    }
    boolean isValidPair(int leftvalue,int rightvalue)
    {
        return (long)leftvalue>2L*rightvalue;
    }
    void merge(int nums[],int low,int mid,int high)
    {
        int []temp=new int[high-low+1];
        int left=low;
        int right=mid+1;
        int k=0;
        while(left<=mid&&right<=high)
        {
            if(nums[left]<=nums[right])
            {
                temp[k++]=nums[left++];
            }
            else
            {
                temp[k++]=nums[right++];
            }
        }
        //leftoevr left array elements
        while(left<=mid)
        {
            temp[k++]=nums[left++];
        }        
        while(right<=high)
        {
            temp[k++]=nums[right++];
        }
        System.arraycopy(temp,0,nums,low,temp.length);
    }
}