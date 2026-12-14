class Solution {
    public int reachableRooms(int n, int[][] gates) {
        List<List<Integer>> adj = new ArrayList<>(n + 1);
        List<List<Integer>> revAdj = new ArrayList<>(n + 1);
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
            revAdj.add(new ArrayList<>());
        }
        for (int[] gate : gates) {
            int u = gate[0];
            int v = gate[1];
            adj.get(u).add(v);
            revAdj.get(v).add(u);
        }
        boolean[] visited = new boolean[n + 1];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 1; i <= n; i++) {
            if (!visited[i]) {
                dfs1(i, adj, visited, stack);
            }
        }
        int[] sccId = new int[n + 1];
        Arrays.fill(sccId, -1);
        int sccCount = 0;
        while (!stack.isEmpty()) {
            int curr = stack.pop();
            if (sccId[curr] == -1) {
                dfs2(curr, revAdj, sccId, sccCount);
                sccCount++;
            }
        }
        int[] outDegree = new int[sccCount];
        for (int u = 1; u <= n; u++) {
            for (int v : adj.get(u)) {
                if (sccId[u] != sccId[v]) {
                    outDegree[sccId[u]]++;
                }
            }
        }
        int sinkScc = -1;
        for (int i = 0; i < sccCount; i++) {
            if (outDegree[i] == 0) {
                if (sinkScc != -1) {
                    return 0; 
                }
                sinkScc = i;
            }
        }
        int count = 0;
        for (int i = 1; i <= n; i++) {
            if (sccId[i] == sinkScc) {
                count++;
            }
        }
        return count;
    }
    private void dfs1(int u, List<List<Integer>> adj, boolean[] visited, Deque<Integer> stack) {
        visited[u] = true;
        for (int v : adj.get(u)) {
            if (!visited[v]) {
                dfs1(v, adj, visited, stack);
            }
        }
        stack.push(u);
    }
    private void dfs2(int u, List<List<Integer>> revAdj, int[] sccId, int currentScc) {
        sccId[u] = currentScc;
        for (int v : revAdj.get(u)) {
            if (sccId[v] == -1) {
                dfs2(v, revAdj, sccId, currentScc);
            }
        }
    }
}