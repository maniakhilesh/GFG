class Solution 
{
    ArrayList<ArrayList<Integer>> ans;
    private void dfs(int u,int x,boolean[] visited,ArrayList<ArrayList<Integer>> adj)
    {
        for(int v:adj.get(u))
        {
            if(!visited[v])
            {
                visited[v]=true;
                ans.get(v).add(x);
                dfs(v,x,visited,adj);
            }
        }
    }
    public ArrayList<ArrayList<Integer>> findAncestors(
        ArrayList<ArrayList<Integer>> adj) {
        // Code here
        ans=new ArrayList<>();
        int V=adj.size();

        for(int i=0;i<V;i++)ans.add(new ArrayList<>());

        for(int i=0;i<V;i++)
        {
            boolean[] visited=new boolean[V];
            visited[i]=true;
            dfs(i,i,visited,adj);
        }
        return ans;

    }
}