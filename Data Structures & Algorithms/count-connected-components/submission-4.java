class Solution {
    public int countComponents(int n, int[][] edges) {
        int connectedComponents=0;

        List<Integer>[] adj = new ArrayList[n];

        for(int i=0;i<n;i++){
            adj[i] = new ArrayList<>();
        }

        for(int[] edge : edges){
            adj[edge[0]].add(edge[1]);
            adj[edge[1]].add(edge[0]);
        }

        boolean[] visited = new boolean[n];

        for(int i=0;i<n;i++){
            if(!visited[i]){
                dfs(i,adj,visited);
                connectedComponents++;
            }
        }

        return connectedComponents;
    }

    public void dfs(int curr,List<Integer>[] adj,boolean[] visited){
        visited[curr]=true;

        for(int next : adj[curr]){
            if(!visited[next]){
                dfs(next,adj,visited);
            }
        }
    }
}
