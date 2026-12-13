/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    HashMap<Node,Node> map = new HashMap<>();
    public Node cloneGraph(Node node) {
        if(node==null){
            return null;
        }

        clone(node);
        // HashSet<Node> visited = new HashSet<>();

        // map.put(node,new Node(node.val));

        // Queue<Node> q = new ArrayDeque<>();

        // q.offer(node);
        // visited.add(node);

        // while(!q.isEmpty()){
        //     Node curr = q.poll();

        //     for(Node neighbor : curr.neighbors){
        //         if(!map.containsKey(neighbor)){
        //             map.put(neighbor,new Node(neighbor.val));
        //         }
        //         map.get(curr).neighbors.add(map.get(neighbor));

        //         if(!visited.contains(neighbor)){
        //             visited.add(neighbor);
        //             q.offer(neighbor);
        //         }
        //     }
        // }

        return map.get(node);
    }

    public void clone(Node n){
        if(map.containsKey(n)){
            return;
        }

        map.put(n,new Node(n.val));

        for(Node neighbor : n.neighbors){
            clone(neighbor);
            map.get(n).neighbors.add(map.get(neighbor));
        }
    }
}