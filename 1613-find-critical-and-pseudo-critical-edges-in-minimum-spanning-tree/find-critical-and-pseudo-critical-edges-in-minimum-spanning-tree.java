class Solution {
    class DSU {
        int[] parent;
        int[] rank;
        DSU(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }
        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }
        void union(int u, int v) {
            int pu = find(u);
            int pv = find(v);
            if (pu == pv) return;
            if (rank[pu] < rank[pv]) {
                parent[pu] = pv;
            } else if (rank[pu] > rank[pv]) {
                parent[pv] = pu;
            } else {
                parent[pv] = pu;
                rank[pu]++;
            }
        }
    }
    public List<List<Integer>> findCriticalAndPseudoCriticalEdges(
        int n, int[][] edges) {
        int m = edges.length;
        // Add original index to every edge
        int[][] arr = new int[m][4];
        for (int i = 0; i < m; i++) {
            arr[i][0] = edges[i][0];
            arr[i][1] = edges[i][1];
            arr[i][2] = edges[i][2];
            arr[i][3] = i;
        }
        // Sort by weight
        Arrays.sort(arr, (a, b) ->
            Integer.compare(a[2], b[2]));
        // Find normal MST weight
        int mstWeight = kruskal(n, arr, -1, -1);
        List<Integer> critical = new ArrayList<>();
        List<Integer> pseudo = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            // Test 1: Exclude current edge
            int without = kruskal(n, arr, i, -1);
            if (without > mstWeight) {
                critical.add(arr[i][3]);
                continue;
            }
            // Test 2: Force include current edge
            int with = kruskal(n, arr, -1, i);
            if (with == mstWeight) {
                pseudo.add(arr[i][3]);
            }
        }
        List<List<Integer>> result = new ArrayList<>();
        result.add(critical);
        result.add(pseudo);
        return result;
    }
    int kruskal(int n, int[][] edges, int skip, int force) {
        DSU dsu = new DSU(n);
        int weight = 0;
        int count = 0;
        // Force include an edge
        if (force != -1) {
            int u = edges[force][0];
            int v = edges[force][1];
            int wt = edges[force][2];
            dsu.union(u, v);
            weight += wt;
            count++;
        }
        // Normal Kruskal
        for (int i = 0; i < edges.length; i++) {
            if (i == skip || i == force) continue;
            int u = edges[i][0];
            int v = edges[i][1];
            int wt = edges[i][2];
            if (dsu.find(u) != dsu.find(v)) {
                dsu.union(u, v);
                weight += wt;
                count++;
            }
        }
        if (count != n - 1) {
            return Integer.MAX_VALUE;
        }
        return weight;
    }
}
