class Solution {
    int ans=0;
    public int diameter(ArrayList<ArrayList<Integer>> adj) {
        // Code here
        int [] visited = new int[adj.size()];
        dfs(adj, visited, 0);
        return ans;
    }

    int dfs(ArrayList<ArrayList<Integer>> adj, int [] visited, int src){
        visited[src] = 1;

        int temp1 = 0;
        for(int nbr: adj.get(src)){
            if(visited[nbr] != 1){
                int temp2 = 1 + dfs(adj, visited, nbr);
                ans = Math.max(ans, temp1+temp2);

                if(temp2 >= temp1){
                    temp1 = temp2;
                }
            }
        }

        return temp1;
    }
}