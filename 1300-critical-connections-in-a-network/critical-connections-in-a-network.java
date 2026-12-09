class Solution {
    int time=1;
    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        List<List<Integer>> bridges=new ArrayList<>();
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++)adj.add(new ArrayList<>());
        for(List<Integer> edge:connections){
            adj.get(edge.get(0)).add(edge.get(1));
            adj.get(edge.get(1)).add(edge.get(0));
        }
        int[] discovery=new int[n];
        int[] low=new int[n];
        dfs(0,-1,adj,discovery,low,bridges);
        return bridges;
    }
    private void dfs(int curr,int parent,List<List<Integer>> adj,int[] discovery,int[] low,List<List<Integer>> bridges){
        discovery[curr]=low[curr]=time++;
        for(int nei:adj.get(curr)){
            if(nei==parent) continue;
            if(discovery[nei]==0){
                dfs(nei,curr,adj,discovery,low,bridges);
                low[curr]=Math.min(low[curr],low[nei]);
                if(low[nei]>discovery[curr]){
                    List<Integer> bridge=new ArrayList<>();
                    bridge.add(curr);bridge.add(nei);
                    bridges.add(bridge);
                }
            }
            else{
                low[curr]=Math.min(low[curr],low[nei]);
            }
        }
    }
}