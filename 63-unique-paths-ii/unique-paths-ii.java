class Solution {
    public int uniquePathsWithObstacles(int[][] dp) {
        if(dp[0][0]==1 || dp[dp.length-1][dp[0].length-1]==1){
            return 0;
        }
        for(int i=0;i<dp.length;i++){
            for(int j=0;j<dp[0].length;j++){
                if(dp[i][j]==1){
                    dp[i][j]=-1;
                    }
            }
        }
        for(int i=0;i<dp[0].length;i++){
                if(dp[0][i]==-1)
                    break;
                dp[0][i]=1;
        }
        for(int i=0;i<dp.length;i++){
                if(dp[i][0]==-1){
                    break;
                }
                    dp[i][0]=1;
        }
        for(int i=1;i<dp.length;i++){
            for(int j=1;j<dp[0].length;j++){
                if(dp[i][j]!=-1 && dp[i-1][j]!=-1 && dp[i][j-1]!=-1){
                    dp[i][j]=dp[i-1][j]+dp[i][j-1];
                }
                else if(dp[i][j]!=-1 && dp[i-1][j]!=-1){
                    dp[i][j]=dp[i-1][j];
                }
                else if(dp[i][j]!=-1 && dp[i][j-1]!=-1){
                    dp[i][j]=dp[i][j-1];
                }
            }
        }
        return dp[dp.length-1][dp[0].length-1];
    }
}