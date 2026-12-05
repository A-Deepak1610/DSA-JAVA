class Solution {
    int[] parent;
    int[] rank;
    int[] size;
    int maxSize=1;
    private int findParent(int i){
        if(parent[i]==i)return i;
        return parent[i]=findParent(parent[i]);
    }
    private void union(int i,int j){
        int pi=findParent(i),pj=findParent(j);
        if(pi==pj)return;
        if(rank[pi]<rank[pj]){
            parent[pi]=pj;
            size[pj]+=size[pi];
        }
        else if(rank[pj]<rank[pi]){
            parent[pj]=pi;
            size[pi]+=size[pj];
        }
        else{
            parent[pi]=pj;
            rank[pj]++;
            size[pj]+=size[pi];
        }
        maxSize=Math.max(maxSize,size[pi]);
        maxSize=Math.max(maxSize,size[pj]);
    }
    public int largestIsland(int[][] grid) {
        int n=grid.length;
        parent=new int[n*n];
        rank=new int[n*n];
        size=new int[n*n];
        for(int i=0;i<n*n;i++){
            parent[i]=i;
            size[i]=1;
        }
        int[][] d={{1,0},{-1,0},{0,1},{0,-1}};
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1){
                    for(int[] dr:d){
                        int r=i+dr[0],c=j+dr[1];
                        if(r>=0&&r<n&&c>=0&&c<n&&grid[r][c]==1){
                            union(i*n+j,r*n+c);
                        }
                    }
                }
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==0){
                    Set<Integer> up=new HashSet<>();
                    for(int[] dr:d){
                        int r=i+dr[0],c=j+dr[1];
                        if(r>=0&&r<n&&c>=0&&c<n&&grid[r][c]==1){
                            int p=findParent(r*n+c);
                            up.add(p);
                        }
                    }
                    int sz=1;
                    for(Integer p:up){
                        sz+=size[p];
                    }
                    maxSize=Math.max(maxSize,sz);
                }
            }
        }
        return maxSize;
    }
}