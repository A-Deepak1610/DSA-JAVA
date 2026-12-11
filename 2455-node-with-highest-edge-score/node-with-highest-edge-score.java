class Solution {
    public int edgeScore(int[] edges) {
        int n=edges.length;
        long[] weight=new long[n];
        for(int i=0;i<n;i++){
            if(edges[i]!=-1)weight[edges[i]]+=i;
        }
        int node=0;
        long maxW=0;
        for(int i=0;i<n;i++){
            if(weight[i]>maxW){
                maxW=weight[i];
                node=i;
            }
        }
        return node;
    }
}