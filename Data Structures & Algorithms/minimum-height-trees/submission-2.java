class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        List<Integer>[] adj = new ArrayList[n];

        for(int i=0;i<n;i++){
            adj[i] = new ArrayList<>();
        }

        for(int[] edge : edges){
            adj[edge[0]].add(edge[1]);
            adj[edge[1]].add(edge[0]);
        }

        int[] height = new int[n];
        int min=Integer.MAX_VALUE;

        for(int i=0;i<n;i++){
            height[i]=height(adj,i);
            min=Math.min(min,height[i]);
        }

        List<Integer> ans = new ArrayList<>();

        for(int i=0;i<n;i++){
            if(height[i]==min){
                ans.add(i);
            }
        }

        return ans;
    }

    public int height(List<Integer>[] adj,int node){
        Queue<Integer> q = new ArrayDeque<>();
        HashSet<Integer> visited = new HashSet<>();
        visited.add(node);
        q.offer(node);
        int height=0;

        while(!q.isEmpty()){
            int size = q.size();
            for(int i=0;i<size;i++){
                int curr = q.poll();
                for(int next : adj[curr]){
                    if(!visited.contains(next)){
                        q.offer(next);
                        visited.add(next);
                    }
                }
            }
            height++;
        }

        return height;
    }
}