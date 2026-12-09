class Solution {
    public int maximalRectangle(char[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;
        int[][] dprow=new int[n][m];
        int area=0;
        
        for(int i=0;i<n;i++){
            dprow[i][0]=((matrix[i][0])-'0')+dprow[i][0];
            for(int j=1;j<m;j++){
            if(matrix[i][j]=='0'){
                dprow[i][j]=0;
            }
            else{
            dprow[i][j]=dprow[i][j-1]+(matrix[i][j]-'0');
            }}
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                int minwidth=Integer.MAX_VALUE;
                for(int k=i;k>=0;k--){
                    if(dprow[k][j]==0){
                        break;
                    }
                    minwidth=Math.min(minwidth,dprow[k][j]);
                    int height=i-k+1;
                    area=Math.max(area,minwidth*height);
                }
            }
        } return area;
    }
}