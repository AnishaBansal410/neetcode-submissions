class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->a[1]-b[1]);

        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i:nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }

        for(Map.Entry<Integer,Integer> e:map.entrySet()){
            pq.offer(new int[]{e.getKey(),e.getValue()});
            if(pq.size()>k){
                pq.poll();
            }
        }

        int[] ans = new int[pq.size()];
        int i=0;

        while(!pq.isEmpty()){
            ans[i++]=pq.poll()[0];
        }

        return ans;
    }
}
