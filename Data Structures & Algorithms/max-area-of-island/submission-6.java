class Solution {
    int[][] directions = {{0,1},{0,-1},{1,0},{-1,0}};

    public int maxAreaOfIsland(int[][] grid) {
        int maxArea=0;

        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==1){
                    maxArea = Math.max(maxArea,dfs(grid,i,j));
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
