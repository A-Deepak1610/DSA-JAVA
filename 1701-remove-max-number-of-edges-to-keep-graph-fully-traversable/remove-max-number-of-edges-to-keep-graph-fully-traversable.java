class DSU{
    int[] parent;
    int[] rank;
    DSU(int n){
        parent=new int[n+1];
        rank=new int[n+1];
        for(int i=1;i<=n;i++)parent[i]=i;
    }
    public int findParent(int i){
        if(parent[i]==i)return i;
        return parent[i]=findParent(parent[i]);
    }
    public boolean union(int i,int j){
        int pi=findParent(i),pj=findParent(j);
        if(pi==pj)return false;
        if(rank[pi]<rank[pj]){
            parent[pi]=pj;
        }
        else if(rank[pj]<rank[pi]){
            parent[pj]=pi;
        }
        else{
            parent[pi]=pj;
            rank[pj]++;
        }
        return true;
    }
}
class Solution {
    public int maxNumEdgesToRemove(int n, int[][] edges) {
        DSU a=new DSU(n);
        DSU b=new DSU(n);
        int remove=0;
        for(int[] edge:edges){
            if(edge[0]==3){
                boolean ar=a.union(edge[1],edge[2]);
                boolean br=b.union(edge[1],edge[2]);
                if(!ar&&!br)remove++;
            }
        }
        for(int[] edge:edges){
            if(edge[0]==1){
                if(a.findParent(edge[1])==a.findParent(edge[2]))remove++;
                else a.union(edge[1],edge[2]);
            }
        }
        for(int[] edge:edges){
            if(edge[0]==2){
                if(b.findParent(edge[1])==b.findParent(edge[2]))remove++;
                else b.union(edge[1],edge[2]);
            }
        }
        Set<Integer> ap=new HashSet<>();
        Set<Integer> bp=new HashSet<>();
        for(int i=1;i<=n;i++){
            ap.add(a.findParent(i));
            bp.add(b.findParent(i));
        }
        if(ap.size()>1||bp.size()>1)return -1;
        return remove;
    }
}