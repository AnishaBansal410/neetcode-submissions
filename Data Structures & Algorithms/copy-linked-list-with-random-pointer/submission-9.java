/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    HashMap<Node,Node> map = new HashMap<>();

    public Node copyRandomList(Node head) {
        if(head==null){
            return null;
        }

        if(map.containsKey(head)){
            return map.get(head);
        }

        Node curr = head;

        while(curr!=null){
            if(!map.containsKey(curr)){
                map.put(curr,new Node(curr.val));
            }
            if(curr.random!=null && !map.containsKey(curr.random)){
                map.put(curr.random,new Node(curr.random.val));
            }
            if(curr.next!=null && !map.containsKey(curr.next)){
                map.put(curr.next,new Node(curr.next.val));
            }

            map.get(curr).random = map.get(curr.random);
            map.get(curr).next = map.get(curr.next);
            curr = curr.next;
        }

        return map.get(head);
    }
}
