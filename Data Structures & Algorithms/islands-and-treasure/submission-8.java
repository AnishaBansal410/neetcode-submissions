class Solution {
    int[][] directions = {{0,1},{0,-1},{1,0},{-1,0}};

    public void islandsAndTreasure(int[][] grid) {
        Queue<int[]> q = new ArrayDeque<>();

        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==0){
                    q.offer(new int[]{i,j});
                }
            }
        }

        while(!q.isEmpty()){
            // int size=q.size();

            // for(int i=0;i<size;i++){
                int[] curr = q.poll();

                for(int[] d:directions){
                    int nx = curr[0]+d[0];
                    int ny = curr[1]+d[1];

                    if(nx<0 || ny<0 || nx>=grid.length || ny>=grid[0].length || grid[nx][ny]!=Integer.MAX_VALUE){
                        continue;
                    }

                    grid[nx][ny] = grid[curr[0]][curr[1]]+1;
                    q.offer(new int[]{nx,ny});
                }
            // }
        }
    }
}
