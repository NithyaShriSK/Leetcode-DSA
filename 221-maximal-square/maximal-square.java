class Solution {
    public int maximalSquare(char[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;
        int[][] dp=new int[n][m];
        for(int i=0;i<n;i++){
            dp[i][0]=matrix[i][0]-'0';
            for(int j=1;j<m;j++){
                if(matrix[i][j]=='0'){
                    dp[i][j]=0;
                }
                else{
                    dp[i][j]=dp[i][j-1]+(matrix[i][j]-'0');
                }
            }
        }
        int area=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(dp[i][j]<=1){
                    area=Math.max(area,dp[i][j]);
                }
                else{
                    int k=i;
                    int minWidth = Integer.MAX_VALUE;
                    while(k>=0 && dp[k][j]>=1){
                        minWidth = Math.min(minWidth, dp[k][j]);
                        int side = Math.min(i-k+1, minWidth);
                        area=Math.max(area,side * side);
                        //System.out.println(area+" "+k+" "+j+" "+i);
                        k--;
                    }
                }
            }
        }return area;
    }
}