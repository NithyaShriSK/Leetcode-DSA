class Solution {
    public int orangesRotting(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int fresh=0;
        int[][] vis=new int[n][m];
        Queue<int[]>q=new LinkedList();
        int level=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==2){
                    q.add(new int[]{i,j});
                    vis[i][j]=1;
                }
                if(grid[i][j]==1){
                    fresh++;
                }
            }
        }
        if(fresh==0){
            return 0;
        }
        level=-1;
        while(!q.isEmpty()){
            int size=q.size();
            level++;
            for(int i=0;i<size;i++){
                int [] arr=q.poll();
                int iind=arr[0];
                int jind=arr[1];
                vis[iind][jind]=1;
                if(iind-1>=0){
                    if(grid[iind-1][jind]==1 && vis[iind-1][jind]!=1){
                        fresh--;
                        grid[iind-1][jind]=2;
                        q.add(new int[]{iind-1,jind});
                    }
                }
                if(iind+1<n){
                    if(grid[iind+1][jind]==1 && vis[iind+1][jind]!=1){
                        fresh--;
                        grid[iind+1][jind]=2;
                        q.add(new int[]{iind+1,jind});
                    }
                }
                if(jind+1<m){
                    if(grid[iind][jind+1]==1 && vis[iind][jind+1]!=1){
                        fresh--;
                        grid[iind][jind+1]=2;
                        q.add(new int[]{iind,jind+1});
                    }
                }
                if(jind-1>=0){
                    if(grid[iind][jind-1]==1 && vis[iind][jind-1]!=1){
                        fresh--;
                        grid[iind][jind-1]=2;
                        q.add(new int[]{iind,jind-1});
                    }
                }
            }
        }
        System.out.println(fresh);
        if(fresh==0){
            return level;
        }
        else{
            return -1;
        }
    }
}