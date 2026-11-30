import java.util.ArrayList;

class Solution {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        boolean[] vis = new boolean[V];
        boolean[] pathvis = new boolean[V];
        for (int i = 0; i < V; i++) {
            if (!vis[i]) {
                if (dfs(i, adj, vis, pathvis)) {
                    return true;
                }
            }
        }
        return false;
    }
    private boolean dfs(int node, ArrayList<ArrayList<Integer>> adj, boolean[] vis, boolean[] pathvis) {
        vis[node] = true;
        pathvis[node] = true;

        for (int neighbor : adj.get(node)) {
            if (!vis[neighbor]) {
                if (dfs(neighbor, adj, vis, pathvis)) {
                    return true;
                }
            } else if (pathvis[neighbor]) {
                return true;
            }
        }
        pathvis[node] = false;
        return false;
    }
}