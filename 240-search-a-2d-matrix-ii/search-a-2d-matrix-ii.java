class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        //starting at top right
        int m=matrix.length;
        int n=matrix[0].length;
        int row=0;
        int col=n-1;
        while(row>=0&&row<m&&col>=0&&col<n)
        {
            int val=matrix[row][col];
            if(val==target)
            return true;
            else if(val>target)
            {
                //go to smaller elements (in the row)
                col--;
            }
            else if(val<target)
            //go to larger elements in the column
            row++;
        }
        return false;
    }
}