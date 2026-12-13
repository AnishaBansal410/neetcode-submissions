class Solution {
    int[][] directions = {{0,1},{0,-1},{1,0},{-1,0}};

    public int maxAreaOfIsland(int[][] grid) {
        int maxArea=0;
        Queue<int[]> q = new ArrayDeque<>();

        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==1){
                    q.offer(new int[]{i,j});
                    grid[i][j]=0;
                    int area=1;

                    while(!q.isEmpty()){
                        int[] curr = q.poll();
                        for(int[] d:directions){
                            int nx = d[0]+curr[0];
                            int ny = d[1]+curr[1];

                            if(nx<0 || ny<0 || nx>=grid.length || ny>=grid[0].length || grid[nx][ny]==0){
                                continue;
                            }

                            area++;
                            q.offer(new int[]{nx,ny});
                            grid[nx][ny]=0;
                        }                        
                    }
                    maxArea = Math.max(maxArea,area);
                }
            }
        }

        return maxArea;
    }

    public int dfs(int[][] grid,int i,int j){
        grid[i][j]=0;
        
        int area=1;

        for(int[] d:directions){
            int nx = d[0]+i;
            int ny = d[1]+j;

            if(nx<0 || ny<0 || nx>=grid.length || ny>=grid[0].length || grid[nx][ny]==0){
                continue;
            }

            area+=dfs(grid,nx,ny);
        }

        return area;
    }
}
