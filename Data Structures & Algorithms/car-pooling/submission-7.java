class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        Arrays.sort(trips,(a,b)->a[1]-b[1]);

        int count=0;

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->a[2]-b[2]);

        for(int[] trip : trips){
            while(!pq.isEmpty() && pq.peek()[2]<=trip[1]){
                count-=pq.poll()[0];
            }
            count+=trip[0];
            if(count>capacity){
                return false;
            }

            pq.offer(trip);
        }

        return true;
    }
}