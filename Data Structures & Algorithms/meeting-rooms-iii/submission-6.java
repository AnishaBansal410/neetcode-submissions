class Solution {
    public int mostBooked(int n, int[][] meetings) {
        Arrays.sort(meetings,(a,b)->a[0]-b[0]);
        
        PriorityQueue<Integer> available = new PriorityQueue<>();

        PriorityQueue<long[]> used = new PriorityQueue<>((a,b) -> a[0]!=b[0] ? Long.compare(a[0],b[0]) : Long.compare(a[1],b[1]));

        for(int i=0;i<n;i++){
            available.offer(i);
        }

        int[] count = new int[n];

        for(int[] meeting : meetings){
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
                long t = meeting[1]-meeting[0];
                used.offer(new long[]{curr[0]+t,curr[1]});
            }
        }

        int max=0;

        for(int i:count){
            max = Math.max(max,i);
        }

        for(int i=0;i<n;i++){
            if(count[i]==max){
                return i;
            }
        }

        return -1;
    }
}