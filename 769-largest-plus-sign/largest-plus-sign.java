class Solution {
    int u(int[][] dp,int i,int j){
        if(i<0 || dp[i][j]<0){
            return 0;
        }return 1+u(dp,i-1,j);
    }
    int d(int[][] dp,int i,int j){
        if(i>=dp.length || dp[i][j]<0){
            return 0;
        }return 1+d(dp,i+1,j);
    }
    
    int r(int[][] dp,int i,int j){
        if(j>=dp.length || dp[i][j]<0){
            return 0;
        }return 1+r(dp,i,j+1);
    }
    public int orderOfLargestPlusSign(int n, int[][] mines) {
        int[][] dp=new int[n][n];
        for(int i=0;i<mines.length;i++){
            int[] val=mines[i];
            dp[val[0]][val[1]]=-1;
        }
        
        for(int i=0;i<n;i++){
            int count=0;
            for(int j=0;j<n;j++){
                if(dp[i][j]==-1){
                    count=0;
                    continue;
                }
                count++;
                dp[i][j]=count;
            }
        }
        int area=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(dp[i][j]==-1)continue;
                int left=dp[i][j];
                int right=r(dp,i,j);
                int up=u(dp,i,j);
                int down=d(dp,i,j);
                int temp=Math.min(left,Math.min(right,up));
                area=Math.max(area,Math.min(down,temp));
            }
        }
        return area;
    }
}