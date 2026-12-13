class Solution {
    int[][] directions = {{0,1},{0,-1},{1,0},{-1,0}};
    int perimeter=0;
    boolean[][] visited;

    public int islandPerimeter(int[][] grid) {
        // Queue<int[]> q = new ArrayDeque<>();
        visited = new boolean[grid.length][grid[0].length];

        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==1){
                    // q.offer(new int[]{i,j});
                    // visited[i][j]=true;
                    dfs(grid,i,j);
                    return perimeter;
                }
            }
        }

        // while(!q.isEmpty()){
        //     int[] curr = q.poll();
        //     for(int[] d:directions){
        //         int nx = curr[0]+d[0];
        //         int ny = curr[1]+d[1];

        //         if(nx<0||ny<0||nx>=grid.length||ny>=grid[0].length||grid[nx][ny]==0){
        //             perimeter++;
        //             continue;
        //         }
        //         if(!visited[nx][ny]){
        //             q.offer(new int[]{nx,ny});
        //             visited[nx][ny]=true;
        //         }
        //     }
        // }

        return perimeter;
    }

    public void dfs(int[][] grid, int i, int j){
        visited[i][j]=true;

        for(int[] d:directions){
            int nx = i+d[0];
            int ny = j+d[1];

            if(nx<0||ny<0||nx>=grid.length||ny>=grid[0].length||grid[nx][ny]==0){
                perimeter++;
                continue;
            }
            if(!visited[nx][ny]){
                dfs(grid,nx,ny);
            }
        }
    }
}