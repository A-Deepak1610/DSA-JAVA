class Solution {
    int[] parent;
    int[] rank;
    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
    void union(int x, int y) {
        int px = find(x);
        int py = find(y);
        if (px == py) return;
        if (rank[px] < rank[py]) {
            parent[px] = py;
        } 
        else if (rank[px] > rank[py]) {
            parent[py] = px;
        } 
        else {
            parent[px] = py;
            rank[py]++;
        }
    }
    public int removeStones(int[][] stones) {
        int offset = 10001;
        int n = 20002;
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        for (int[] stone : stones) {
            union(stone[0], stone[1] + offset);
        }
        Set<Integer> set = new HashSet<>();
        for (int[] stone : stones) {
            set.add(find(stone[0]));
        }
        return stones.length - set.size();
    }
}
