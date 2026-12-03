class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;
        int[][] dp=new int[n][m];
        for(int i=0;i<m;i++){
            dp[0][i]=matrix[0][i];
        }
        for(int i=1;i<n;i++){
            for(int j=0;j<m;j++){
                if(j-1 !=-1 && j+1 <m){
                    dp[i][j]=Math.min(matrix[i][j]+dp[i-1][j-1],Math.min(matrix[i][j]+dp[i-1][j+1],matrix[i][j]+dp[i-1][j]));
                }
                else if(j-1==-1){
                    dp[i][j]=Math.min(matrix[i][j]+dp[i-1][j],matrix[i][j]+dp[i-1][j+1]);
                }
                else if(j+1>=m){
                    dp[i][j]=Math.min(matrix[i][j]+dp[i-1][j-1],matrix[i][j]+dp[i-1][j]);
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