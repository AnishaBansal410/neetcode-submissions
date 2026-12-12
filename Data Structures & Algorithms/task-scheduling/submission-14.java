class Solution {
    public int leastInterval(char[] tasks, int n) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        Queue<int[]> q = new ArrayDeque<>();

        int[] freq = new int[26];

        for(char c:tasks){
            freq[c-'A']++;
        }

        for(int i:freq){
            if(i!=0){
                pq.offer(i);
            }
        }

        int time=0;

        while(!q.isEmpty() || !pq.isEmpty()){
            if(pq.isEmpty()){
                time=q.peek()[1];
            }
            else{
                time++;
            }
            while(!q.isEmpty() && q.peek()[1]<=time){
                pq.offer(q.poll()[0]);
            }

            if(!pq.isEmpty()){
                int curr = pq.poll();
                curr--;
                if(curr>0){
                    q.offer(new int[]{curr,time+n+1});
                }
            }
        }

        return time;
    }
}
