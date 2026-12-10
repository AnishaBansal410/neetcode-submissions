class Solution {
    int[][] dp;

    public boolean stoneGame(int[] piles) {
        dp = new int[piles.length][piles.length];
        for(int i=0;i<piles.length;i++){
            Arrays.fill(dp[i],-1);
        }
        int total=0;
        for(int i:piles){
            total+=i;
        }
        int aliceScore = dfs(0,piles.length-1,piles);
        return aliceScore>total-aliceScore;
    }

    public int dfs(int st,int end,int[] piles){
        if(st>end){
            return 0;
        }
        if(dp[st][end]!=-1){
            return dp[st][end];
        }
        
        boolean even = (end-st+1)%2==0;

        int left = even ? piles[st] : 0;
        int right = even ? piles[end] : 0;

        dp[st][end] = Math.max(left+dfs(st+1,end,piles),right+dfs(st,end-1,piles));

        return dp[st][end];
    }
}