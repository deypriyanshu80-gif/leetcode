class Solution {
    public int findKthPositive(int[] arr, int k) {
        int low=0;
        int high=arr.length-1;
        while(low<=high)
        {
            int mid=low+(high-low)/2;
            int missing=arr[mid]-(mid+1);
            if(missing < k) //meaning we need more missing numbers , so we extend our search to right
            {
                low=mid+1;
            }
            else
            high=mid-1;
        }
return low+k;
    }
}