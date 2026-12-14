class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>>k=new ArrayList<>();
        for(int i=0;i<numRows;i++)
        {List<Integer>row=new ArrayList<>();
            for(int j=0;j<=i;j++)
            {
                if(j==0||j==i)
                row.add(1);
                else{
                int sum=k.get(i-1).get(j-1)+k.get(i-1).get(j);
               row.add(sum);
                }
            }
            k.add(row);
        }
 return k;
    }
}