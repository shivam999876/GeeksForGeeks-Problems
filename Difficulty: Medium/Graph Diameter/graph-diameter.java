class Solution {
    public int diameter(ArrayList<ArrayList<Integer>> adj) {
        int[] firstBfs = bfs(0, adj);
        int[] secondBfs = bfs(firstBfs[0], adj);
        return secondBfs[1];
    }

    private int[] bfs(int start, ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        boolean[] visited = new boolean[n];
        Queue<int[]> queue = new LinkedList<>();

        queue.offer(new int[]{start, 0});
        visited[start] = true;

        int farthestNode = start;
        int maxDist = 0;

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int node = curr[0];
            int dist = curr[1];

            if (dist > maxDist) {
                maxDist = dist;
                farthestNode = node;
            }

            for (int neighbor : adj.get(node)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(new int[]{neighbor, dist + 1});
                }
            }
        }

        return new int[]{farthestNode, maxDist};
    }
}