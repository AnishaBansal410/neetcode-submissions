class Solution {
    int[] ans;
    int j=0;

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<Integer>[] adj = new ArrayList[numCourses];

        for(int i=0;i<numCourses;i++){
            adj[i] = new ArrayList<>();
        }

        ans = new int[numCourses];

        // int[] indegree = new int[numCourses];

        // int processed=0;

        for(int[] pre : prerequisites){
            adj[pre[1]].add(pre[0]);
            // indegree[pre[0]]++;
        }

        int[] visited = new int[numCourses];

        // Queue<Integer> q = new ArrayDeque<>();

        // for(int i=0;i<numCourses;i++){
        //     if(indegree[i]==0){
        //         q.offer(i);
        //         ans[j++]=i;
        //         processed++;
        //     }
        // }

        // while(!q.isEmpty()){
        //     int curr = q.poll();

        //     for(int next:adj[curr]){
        //         indegree[next]--;
        //         if(indegree[next]==0){
        //             q.offer(next);
        //             ans[j++]=next;
        //             processed++;
        //         }
        //     }
        // }

        // if(processed!=numCourses){
        //     return new int[]{};
        // }

        for(int i=0;i<numCourses;i++){
            if(visited[i]==0 && dfs(i,adj,visited)){
                return new int[]{};
            }
        }

        int st=0,end=numCourses-1;

        while(st<end){
            int tmp = ans[st];
            ans[st]=ans[end];
            ans[end]=tmp;
            st++;
            end--;
        }
        
        return ans;
    }

    public boolean dfs(int course, List<Integer>[] adj,int[] visited){
        visited[course]=1;

        for(int next : adj[course]){
            if(visited[next]==1){
                return true;
            }
            if(visited[next]==0 && dfs(next,adj,visited)){
                return true;
            }
        }

        ans[j++]=course;
        visited[course]=2;
        return false;
    }
}
