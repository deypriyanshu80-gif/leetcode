class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer>k=new ArrayList<>();
                List<List<Integer>>love=new ArrayList<>();
        for(int i=0;i<=rowIndex;i++)
        {List<Integer>row=new ArrayList<>();
            for(int j=0;j<=i;j++)
            {
                if(j==0||j==i)
                row.add(1);
                else{
                int sum=love.get(i-1).get(j-1)+love.get(i-1).get(j);
               row.add(sum);
                }
            }
            love.add(row);
        }
        for(int j=0;j<=rowIndex;j++)
        {
            int sum=love.get(rowIndex).get(j);
            k.add(sum);
        }
 return k;
    }
}