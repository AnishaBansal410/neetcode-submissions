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
    
    public Node copyRandomList(Node head) {
        if(head==null){
            return null;
        }
        HashMap<Node,Node> map = new HashMap<>();

        map.put(head,new Node(head.val));

        Node curr = head;

        while(curr!=null){
            if(curr.next!=null && !map.containsKey(curr.next)){
                map.put(curr.next,new Node(curr.next.val));
            }
            if(curr.random!=null && !map.containsKey(curr.random)){
                map.put(curr.random,new Node(curr.random.val));
            }

            map.get(curr).next = map.get(curr.next);
            map.get(curr).random = map.get(curr.random);

            curr=curr.next;            
        }

        return map.get(head);
    }
}
