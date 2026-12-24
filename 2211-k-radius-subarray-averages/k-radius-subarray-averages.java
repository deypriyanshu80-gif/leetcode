// class Solution {
//     public int[] getAverages(int[] nums, int k) {
//      int n=nums.length;
//      int prefix[]=new int[n];
//     for(int i=0;i<n;i++)
//     {
//        if((i-k)>=0&&(i+k)<n)
//        {
//         int j=i-k;
//         int sum=0;
//         while(j<=(i+k))
//         {
//              sum=sum+nums[j];
            
//             j++;
//         }
//         prefix[i]=sum/(k-i+k+i+1);
//        }    
//        else
//        prefix[i]=-1;
//     }
//  return prefix;
//     }
// }
class Solution {
   public int[] getAverages(int[] nums, int k) {
    int n=nums.length;
    long prefix[]=new long[n+1];//to cater the 42nd large edge case
    int ans[]=new int[n];
    for(int i=0;i<n;i++)
    {
        prefix[i+1]=prefix[i]+nums[i];
    }
  //prefix=[0,7,11,14,23,24,32,37,39,45]  
for(int i=0;i<n;i++)
{
    if((i-k>=0)&&(i+k<n))
    {
        long sum=prefix[i+k+1]-prefix[i-k];
        ans[i]=(int)(sum/(2*k+1));//2*k+1=window size
    }
    else
    ans[i]=-1;
}
   return ans;
   }
}