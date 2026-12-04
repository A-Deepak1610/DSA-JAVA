class Solution {
    int[] rank;
    int[] parent;
    private void union(int i,int j){
        int pi=findParent(i),pj=findParent(j);
        if(pi==pj)return ;
        if(rank[pi]<rank[pj]){
            parent[pi]=pj;
        }
        else if(rank[pi]>rank[pj]){
            parent[pj]=pi;
        }
        else{
            parent[pi]=pj;
            rank[pj]++;
        }
    }
    private int findParent(int i){
        if(parent[i]==i)return i;
        return parent[i]=findParent(parent[i]);
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n=s.length();
        rank=new int[n];
        parent=new int[n];
        for(int i=0;i<n;i++)parent[i]=i;
        for(List<Integer> pair:pairs){
            union(pair.get(0),pair.get(1));
        }
        Map<Integer,PriorityQueue<Character>> map=new HashMap<>();
        for(int i=0;i<n;i++){
            int p=findParent(i);
            map.putIfAbsent(p,new PriorityQueue<>());
            map.get(p).add(s.charAt(i));
        }
        StringBuilder res=new StringBuilder();
        for(int i=0;i<n;i++){
            int p=findParent(i);
            res.append(map.get(p).poll());
        }
        return res.toString();
    }
}