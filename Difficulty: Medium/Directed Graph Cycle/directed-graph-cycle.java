class Solution {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] indegree = new int[n]; 
        for(int i = 0;i< n ;i++){
            for(int v : adj.get(i)){
                indegree[v]++; 
            }
        }
        Queue<Integer> Q = new LinkedList<>();
        for(int i=0;i<n;i++){
            if(indegree[i]==0){
                Q.add(i);
            }
        }
        int cnt = 0;
        while(Q.size()>0){
            int f = Q.poll();
            cnt++;
            for(int v : adj.get(f)){
                indegree[v]--;
                if(indegree[v]==0){
                    Q.add(v);
                }
            }
        }
        return (cnt==n) ? false : true;
    }
}