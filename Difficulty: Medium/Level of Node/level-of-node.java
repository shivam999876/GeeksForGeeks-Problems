class Solution {
    public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
        int V = adj.size();
        if (x < 0 || x >= V) {
            return -1;
        }
        boolean[] visited = new boolean[V];
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{0, 0});
        visited[0] = true;
        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int node = current[0];
            int level = current[1];

            if (node == x) {
                return level;
            }

            for (int neighbor : adj.get(node)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(new int[]{neighbor, level + 1});
                }
            }
        }
        return -1;
    }
}