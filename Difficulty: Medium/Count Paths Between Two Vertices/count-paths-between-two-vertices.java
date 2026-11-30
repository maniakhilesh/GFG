class Solution {
    static final int MOD = 1000000007;

    private int dfs(ArrayList<ArrayList<Integer>> adj, int curr, int target, int[] dp) {
        if (curr == target) {
            return 1;
        }
        if (dp[curr] != -1) {
            return dp[curr];
        }

        long ways = 0;
        for (int nxt : adj.get(curr)) {
            ways = (ways + dfs(adj, nxt, target, dp)) % MOD;
        }
        return dp[curr] = (int) ways;
    }

    public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        // code here

        int n = adj.size();
        int[] dp = new int[n];
        Arrays.fill(dp, -1);
        return dfs(adj, u, v, dp);
    }
}