class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int[][] pair = new int[position.length][2];

        for(int i=0;i<position.length;i++){
            pair[i] = new int[]{position[i],speed[i]};
        }

        double time=0;

        int fleets=0;

        Arrays.sort(pair,(a,b)->b[0]-a[0]);

        for(int[] p : pair){
            double curr = (double)(target-p[0])/p[1];

            if(curr>time){
                fleets++;
                time=curr;
            }
        }

        return fleets;
    }
}
