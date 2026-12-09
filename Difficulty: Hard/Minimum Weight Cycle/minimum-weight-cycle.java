class Solution {
    static class Node {
        int vertex;
        long dist;

        Node(int vertex, long dist) {
            this.vertex = vertex;
            this.dist = dist;
        }
    }

    public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int n = adj.size();
        long ans = Long.MAX_VALUE;

        for (int u = 0; u < n; u++) {
            for (ArrayList<Integer> edge : adj.get(u)) {
                int v = edge.get(0);
                int w = edge.get(1);

                if (u >= v) continue;

                long[] dist = new long[n];
                Arrays.fill(dist, Long.MAX_VALUE);

                PriorityQueue<Node> pq = new PriorityQueue<>(
                    (a, b) -> Long.compare(a.dist, b.dist)
                );

                dist[u] = 0;
                pq.offer(new Node(u, 0));

                while (!pq.isEmpty()) {
                    Node cur = pq.poll();

                    int x = cur.vertex;
                    long d = cur.dist;

                    if (d != dist[x]) continue;
                    if (d + w >= ans) break;
                    if (x == v) break;

                    for (ArrayList<Integer> next : adj.get(x)) {
                        int y = next.get(0);
                        int wt = next.get(1);

                        if ((x == u && y == v && wt == w) ||
                            (x == v && y == u && wt == w)) {
                            continue;
                        }

                        long nd = d + wt;

                        if (nd < dist[y]) {
                            dist[y] = nd;
                            pq.offer(new Node(y, nd));
                        }
                    }
                }

                if (dist[v] != Long.MAX_VALUE) {
                    ans = Math.min(ans, dist[v] + w);
                }
            }
        }

        return (int) ans;
    }
}