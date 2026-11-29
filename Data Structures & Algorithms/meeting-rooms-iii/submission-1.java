class Solution {
    public int mostBooked(int n, int[][] meetings) {
        Arrays.sort(meetings, (a,b) -> Integer.compare(a[0], b[0]));

        int[] count = new int[n];

        PriorityQueue<Integer> available = new PriorityQueue<>();

        for(int i=0;i<n;i++){
            available.offer(i);
        }

        PriorityQueue<long[]> used = new PriorityQueue<>((a, b) ->
            a[0] != b[0]
                ? Long.compare(a[0], b[0])
                : Long.compare(a[1], b[1])
        );

        for(int[] meeting : meetings){
            while(!used.isEmpty() && meeting[0]>used.peek()[0]){
                available.offer((int)used.poll()[1]);
            }

            if(!available.isEmpty()){
                int currRoom = available.poll();
                used.offer(new long[]{meeting[1],currRoom});
                count[currRoom]++;
            }
            else{
                long[] curr = used.poll();
                long end = curr[0]+(meeting[1]-meeting[0]);
                used.offer(new long[]{end,curr[1]});
                count[(int)curr[1]]++;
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