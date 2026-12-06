class Solution {
    public ArrayList<ArrayList<Integer>> findAncestors(
        ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            ans.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++) {
            boolean[] visited = new boolean[n];
            dfs(adj, visited, i, i, ans);
        }
        return ans;
    }
    private void dfs(
        ArrayList<ArrayList<Integer>> adj,
        boolean[] visited,
        int source,
        int curr,
        ArrayList<ArrayList<Integer>> ans) {
        visited[curr] = true;
        for (int nei : adj.get(curr)) {
            if (!visited[nei]) {
                ans.get(nei).add(source);
                dfs(adj, visited, source, nei, ans);
            }
        }
    }
}