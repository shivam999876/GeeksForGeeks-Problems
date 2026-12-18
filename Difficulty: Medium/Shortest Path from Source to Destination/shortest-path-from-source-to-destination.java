class Solution {
    private long[] dijkstra(
        ArrayList<ArrayList<ArrayList<Integer>>> adj,
        int src,
        int n
    ) {
        long[] dist = new long[n + 1];
        Arrays.fill(dist, Long.MAX_VALUE);
        PriorityQueue<long[]> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(a[0], b[0])
        );
        dist[src] = 0;
        pq.offer(new long[]{0, src});
        while (!pq.isEmpty()) {
            long[] curr = pq.poll();
            long d = curr[0];
            int node = (int) curr[1];
            if (d > dist[node]) {
                continue;
            }
            for (ArrayList<Integer> edge : adj.get(node - 1)) {
                int next = edge.get(0);
                int weight = edge.get(1);
                long newDist = d + weight;
                if (newDist < dist[next]) {
                    dist[next] = newDist;
                    pq.offer(new long[]{newDist, next});
                }
            }
        }
        return dist;
    }
    public ArrayList<Integer> shortestPath(
        ArrayList<ArrayList<ArrayList<Integer>>> adj,
        int src,
        int dest
    ) {
        int n = adj.size();
        long[] distSrc = dijkstra(adj, src, n);
        long[] distDest = dijkstra(adj, dest, n);
        ArrayList<Integer> ans = new ArrayList<>();
        if (distSrc[dest] == Long.MAX_VALUE) {
            ans.add(-1);
            return ans;
        }
        int current = src;
        ans.add(current);
        while (current != dest) {
            int smallest = Integer.MAX_VALUE;
            for (ArrayList<Integer> edge : adj.get(current - 1)) {
                int next = edge.get(0);
                int weight = edge.get(1);
                if (distSrc[current] + weight == distSrc[next]
                    && distSrc[next] + distDest[next] == distSrc[dest]) {
                    smallest = Math.min(smallest, next);
                }
            }
            current = smallest;
            ans.add(current);
        }
        return ans;
    }
}