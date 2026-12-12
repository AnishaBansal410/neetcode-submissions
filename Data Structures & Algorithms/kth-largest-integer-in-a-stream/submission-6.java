class KthLargest {

    PriorityQueue<Integer> pq;
    int cap;

    public KthLargest(int k, int[] nums) {
        pq = new PriorityQueue<>();

        cap=k;
        
        for(int i:nums){
            add(i);
        }
    }
    
    public int add(int val) {
        pq.offer(val);

        if(pq.size()>cap){
            pq.poll();
        }

        if(pq.isEmpty()){
            return -1;
        }

        return pq.peek();
    }
}
