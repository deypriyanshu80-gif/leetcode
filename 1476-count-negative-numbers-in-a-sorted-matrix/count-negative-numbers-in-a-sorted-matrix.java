class Solution {
    public int countNegatives(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int row=0;
        int col=n-1;
       int total=0;
        while(row<m&&row>=0&&col<n&&col>=0)
        {
             int val=grid[row][col];
             if(val<0)
             {  
                total+=(m-row);
                col--;
             }
             else
            {
                row++;
            }
        }
    return total;
    }
}