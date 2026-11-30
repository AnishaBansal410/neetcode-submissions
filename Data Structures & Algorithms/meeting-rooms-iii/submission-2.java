class Solution {
    public int mostBooked(int n, int[][] meetings) {
        PriorityQueue<Integer> available = new PriorityQueue<>();
        PriorityQueue<long[]> used = new PriorityQueue<>((a,b)->a[0]!=b[0] ? Long.compare(a[0],b[0]) : Long.compare(a[1],b[1]));

        int[] count = new int[n];

        for(int i=0;i<n;i++){
            available.offer(i);
        }

        Arrays.sort(meetings,(a,b)->a[0]-b[0]);

        for(int[] meeting:meetings){
            while(!used.isEmpty() && used.peek()[0]<=meeting[0]){
                available.offer((int)used.poll()[1]);
            }

            if(!available.isEmpty()){
                int curr = available.poll();
                count[curr]++;
                used.offer(new long[]{(long)meeting[1],(long)curr});
            }
            else{
                long[] curr = used.poll();
                count[(int)curr[1]]++;
                long end = (long)curr[0]+(long)(meeting[1]-meeting[0]);
                used.offer(new long[]{end,curr[1]});
            }
        }

        int ans=0;
        for(int i:count){
            ans=Math.max(i,ans);
        }

        for(int i=0;i<n;i++){
            if(count[i]==ans){
                return i;
            }
        }
        
        return 0;
    }
}