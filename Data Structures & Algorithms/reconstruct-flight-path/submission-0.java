class Solution {

    HashMap<String,PriorityQueue<String>> map = new HashMap<>();
    LinkedList<String> result = new LinkedList<>();

    public List<String> findItinerary(List<List<String>> tickets) {
        for(List<String> s : tickets){
            map.computeIfAbsent(s.get(0),k->new PriorityQueue<>()).offer(s.get(1));
        }

        dfs("JFK");

        return result;
    }

    public void dfs(String s){
        PriorityQueue<String> pq = map.get(s);

        while(pq!=null && !pq.isEmpty()){
            dfs(pq.poll());
        }

        result.addFirst(s);
    }
}
