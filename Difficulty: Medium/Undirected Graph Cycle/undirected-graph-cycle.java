class Solution {

    boolean dfs(int node,int par,ArrayList<ArrayList<Integer>>adj,boolean[]vis){

        vis[node]=true;

        for(int it:adj.get(node)){

            if(!vis[it]){

          if(dfs(it,node,adj,vis))

          return true;

            }else if(it!=par){

                return true;

            }

        }

        return false;

    }

    public boolean isCycle(ArrayList<ArrayList<Integer>>adj) {

    int V=adj.size();

     boolean[]vis=new boolean[V];

     for(int i=0;i<V;i++){

         if(!vis[i]){

             if(dfs(i,-1,adj,vis)) return true;

         }

     }

     return false; 



    }

}

