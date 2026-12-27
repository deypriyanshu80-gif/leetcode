class Solution {
    public int bestClosingTime(String customers) {
        int n=customers.length();
       
        int prefix[]=new int[n+1];
    for(int i=0;i<n;i++)
    {
        if(customers.charAt(i)=='Y')
        {
            prefix[i+1]=1+prefix[i];
        }
        else
        prefix[i+1]=prefix[i];
    }
    //0 1 2 2 3
    int min=Integer.MAX_VALUE;
    int besthour=0;
    for(int i=0;i<n+1;i++)
    {
        int total=(prefix[n]-prefix[i])+(i-prefix[i]);
        if(total<min)
        {
            min=total;
            besthour=i;
        }
    }
    return besthour;
}   

}