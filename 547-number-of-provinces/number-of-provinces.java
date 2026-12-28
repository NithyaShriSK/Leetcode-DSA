class Solution {
    int[] parent;
    int[] rank;
    int find(int x){
        if(parent[x]==x){
            return x;
        }
        return parent[x]=find(parent[x]);
    }
    void union(int[] edge){
        int pu=find(edge[0]);
        int pv=find(edge[1]);
        if(pu==pv){
            return;
        }if(rank[pu]<rank[pv]){
            parent[pu]=pv;
        }
        else if(rank[pu]>rank[pv]){
            parent[pv]=pu;
        }
        else{
            parent[pv]=pu;
            rank[pu]++;
        }
    }
    public int findCircleNum(int[][] isConnected) {
        parent=new int[isConnected.length];
        rank=new int[isConnected[0].length];
        for(int i=0;i<isConnected.length;i++){
            parent[i]=i;
        }
        Arrays.fill(rank,0);
        for(int i=0;i<isConnected.length;i++){
            for(int j=i+1;j<isConnected.length;j++){
                if(i!=j && isConnected[i][j]!=0)
                union(new int[]{i,j});
            }
        }
        int count=0;
        for(int i=0;i<isConnected.length;i++){
            if(find(i)==i){
                count++;
            }
        }
        return count;
    }
}