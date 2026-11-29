class Solution {
    public int minCostConnectPoints(int[][] points) {

        int n = points.length;

        List<int[]>[] adj = new ArrayList[n];

        for(int i=0;i<n;i++){
            adj[i]=new ArrayList<>();
        }

        for(int i=0;i<n;i++){
            int x1 = points[i][0];
            int y1 = points[i][1];

            for(int j=i+1;j<n;j++){
                int x2 = points[j][0];
                int y2 = points[j][1];

                int dist = Math.abs(x1-x2)+Math.abs(y1-y2);

                adj[i].add(new int[]{j,dist});
                adj[j].add(new int[]{i,dist});
            }
        }

        HashSet<Integer> visited = new HashSet<>();

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->a[1]-b[1]);
        pq.offer(new int[]{0,0});

        int cost=0;

        while(visited.size()<n){
            int[] curr = pq.poll();

            if(visited.contains(curr[0])){
                continue;
            }

            cost+=curr[1];

            visited.add(curr[0]);

            for(int[] next : adj[curr[0]]){
                if(visited.contains(next[0])){
                    continue;
                }
                pq.offer(next);
            }
        }

        return cost;
    }
}
