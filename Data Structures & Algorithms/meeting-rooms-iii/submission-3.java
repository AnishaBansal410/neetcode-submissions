class Solution {
    public int mostBooked(int n, int[][] meetings) {
        PriorityQueue<Integer> available = new PriorityQueue<>();
        PriorityQueue<long[]> used = new PriorityQueue<>((a,b)->a[0]!=b[0] ? Long.compare(a[0],b[0]) : Long.compare(a[1],b[1]));

        for(int i=0;i<n;i++){
            available.offer(i);
        }

        int[] count = new int[n];

        Arrays.sort(meetings,(a,b)->a[0]-b[0]);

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
                curr[0]+=meeting[1]-meeting[0];
                used.offer(curr);
                count[(int)curr[1]]++;
            }
        }

        int max=0;

        for(int i=0;i<n;i++){
            max=Math.max(count[i],max);
        }

        for(int i=0;i<n;i++){
            if(count[i]==max){
                return i;
            }
        }

        return 0;
    }
}