class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<Integer>[] adj = new ArrayList[numCourses];

        for(int i=0;i<numCourses;i++){
            adj[i] = new ArrayList<>();
        }

        int[] ans = new int[numCourses];
        int j=0;

        int[] indegree = new int[numCourses];

        int processed=0;

        for(int[] pre : prerequisites){
            adj[pre[1]].add(pre[0]);
            indegree[pre[0]]++;
        }

        Queue<Integer> q = new ArrayDeque<>();

        for(int i=0;i<numCourses;i++){
            if(indegree[i]==0){
                q.offer(i);
                ans[j++]=i;
                processed++;
            }
        }

        while(!q.isEmpty()){
            int curr = q.poll();

            for(int next:adj[curr]){
                indegree[next]--;
                if(indegree[next]==0){
                    q.offer(next);
                    ans[j++]=next;
                    processed++;
                }
            }
        }

        if(processed!=numCourses){
            return new int[]{};
        }

        return ans;
    }
}
