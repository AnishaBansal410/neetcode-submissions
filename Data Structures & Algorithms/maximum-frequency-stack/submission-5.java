class FreqStack {
    HashMap<Integer,Integer> map;
    PriorityQueue<int[]> pq;
    int idx;

    public FreqStack() {
        idx = 0;
        pq = new PriorityQueue<>((a,b)->a[0]!=b[0] ? b[0]-a[0] : b[1]-a[1]);
        map = new HashMap<>();
    }
    
    public void push(int val) {
        map.put(val,map.getOrDefault(val,0)+1);
        pq.offer(new int[]{map.get(val),idx++,val});
    }
    
    public int pop() {
        if(pq.isEmpty()){
            return -1;
        }

        int[] curr = pq.poll();
        map.put(curr[2],map.getOrDefault(curr[2],0)-1);
        return curr[2];
    }
}

/**
 * Your FreqStack object will be instantiated and called as such:
 * FreqStack obj = new FreqStack();
 * obj.push(val);
 * int param_2 = obj.pop();
 */