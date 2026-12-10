class Solution {
    int[] depth;
    int maxSum=-1;
    public int largestSumCycle(int[] edge) {
        int n=edge.length;
        int[] visited=new int[n];
        depth=new int[n];
        for(int i=0;i<n;i++){
            if(visited[i]==0){
                dfs(edge,i,0,visited);
            }
        }
        return maxSum;
    }
    private void dfs(int[] edge,int i,int sum,int[] visited){
        if(visited[i]==1){
            maxSum=Math.max(maxSum,sum-depth[i]);
            return;
        }
        depth[i]=sum;
        visited[i]=1;
        if(edge[i]!=-1)
        dfs(edge,edge[i],sum+i,visited);
        visited[i]=2;
    }
}