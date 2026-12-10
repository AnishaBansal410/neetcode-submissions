class Solution {
    public int mostBooked(int n, int[][] meetings) {

        Arrays.sort(meetings,(a,b)->a[0]-b[0]);

        PriorityQueue<Integer> available = new PriorityQueue<>();

        PriorityQueue<long[]> used = new PriorityQueue<>(
            (a,b)-> a[0]!=b[0] ? Long.compare(a[0],b[0]) : Long.compare(a[1],b[1])
        );

        int[] count = new int[n];

        for(int i=0;i<n;i++){
            available.offer(i);
        }

        for(int[] meeting : meetings){
            while(!used.isEmpty() && used.peek()[0]<=meeting[0]){
                available.offer((int)used.poll()[1]);
            }
            if(!available.isEmpty()){
                int curr = available.poll();
                count[curr]++;
                used.offer(new long[]{meeting[1],curr});
            }
            else{
                long[] curr = used.poll();
                curr[0] = curr[0]+(meeting[1]-meeting[0]);
                count[(int)curr[1]]++;
                used.offer(new long[]{curr[0],curr[1]});
            }
        }

        int ans = 0;

        for(int i:count){
            ans=Math.max(ans,i);
        }

        for(int i=0;i<n;i++){
            if(count[i]==ans){
                return i;
            }
        }

        return -1;
    }
}