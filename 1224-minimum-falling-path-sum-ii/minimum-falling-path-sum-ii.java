class Solution {
    public int minFallingPathSum(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int[][] dp=new int[n][m];
        for(int i=0;i<m;i++){
            dp[0][i]=grid[0][i];
        }
        for(int i=1;i<n;i++){
            for(int j=0;j<m;j++){
                dp[i][j] = Integer.MAX_VALUE;
                for(int k=0;k<m;k++){
                    if(k!=j){
                        dp[i][j]=Math.min(dp[i][j],grid[i][j]+dp[i-1][k]);
                    }
                }
            }
        }
        int min=dp[n-1][0];
        for(int i=0;i<m;i++){
            min=Math.min(dp[n-1][i],min);
        }
        return min;
    }
}