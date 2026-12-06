class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int totalWeight=0;
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->a[2]-b[2]);
        int n=adj.size();
        boolean[] visited=new boolean[n];
        for(ArrayList<Integer> edge : adj.get(0)) {
            pq.add(new int[]{0, edge.get(0), edge.get(1)});
        }
        int v=1;
        visited[0]=true;
        while(v!=n){
            int[] edge=pq.poll();
            if(!visited[edge[1]]){
                totalWeight+=edge[2];
                visited[edge[1]]=true;
                v++;
                for(ArrayList<Integer> e : adj.get(edge[1])) {
                    if(!visited[e.get(0)])
                    pq.add(new int[]{edge[1], e.get(0), e.get(1)});
                }
            }
        }
        return totalWeight;
    }
}
