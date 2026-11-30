class Solution {
    private static final int MOD = 1000000007;
    public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        int V = adj.size();
        int[] dp = new int[V];
        Arrays.fill(dp, -1);
        return dfs(u, v, adj, dp);
    }
    private int dfs(int curr, int dest, ArrayList<ArrayList<Integer>> adj, int[] dp) {
        if (curr == dest) {
            return 1;
        }
        if (dp[curr] != -1) {
            return dp[curr];
        }
        long totalPaths = 0;
        for (int neighbor : adj.get(curr)) {
            totalPaths = (totalPaths + dfs(neighbor, dest, adj, dp)) % MOD;
        }
        return dp[curr] = (int) totalPaths;
    }
}
