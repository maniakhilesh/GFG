class Solution {
    public int findCheapestCost(int V, int[][] edges, int src, int dst, int k) {
        // code here
        int unreachable = Integer.MAX_VALUE;
                int[] cost = new int[V];
                Arrays.fill(cost, unreachable);
                cost[src] = 0;

                for (int step = 0; step <= k; step++) {
                    int[] next = cost.clone();
                    for (int[] edge : edges) {
                        int from = edge[0];
                        int to = edge[1];
                        if (cost[from] != unreachable) {
                            next[to] = Math.min(next[to], cost[from] + edge[2]);
                        }
                    }
                    cost = next;
                }
                return cost[dst] == unreachable ? -1 : cost[dst];
    }
}

