class Solution {
    public int equalPairs(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        List<List<Integer>> li=new ArrayList();
        List<List<Integer>> li2=new ArrayList();
        for(int i=0;i<n;i++){
            List<Integer> res=new ArrayList();
            for(int j=0;j<m;j++){
                res.add(grid[i][j]);
            }
            li.add(res);
        }
        for(int i=0;i<m;i++){
            List<Integer> res=new ArrayList();
            for(int j=0;j<n;j++){
                res.add(grid[j][i]);
            }
            li2.add(res);
        }
        int count=0;
        for(int i=0;i<li.size();i++){
            for(int j=0;j<li2.size();j++){
            if(li.get(i).equals(li2.get(j))){
                count++;
            }}
        }return count;
    }
}