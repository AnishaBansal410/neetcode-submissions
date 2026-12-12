class LRUCache {
    HashMap<Integer,Node> map;
    Node head;
    Node tail;
    int capacity;

    public LRUCache(int capacity) {
        map = new HashMap<>();
        head = new Node(0,0);
        tail = new Node(0,0);
        head.next=tail;
        tail.prev=head;
        this.capacity=capacity;
    }
    
    public int get(int key) {
        if(map.containsKey(key)){
            Node n = map.get(key);
            remove(n);
            addToFront(n);
            return n.value;
        }
        return -1;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            Node n = map.get(key);
            n.value = value;
            remove(n);
            addToFront(n);
            return;
        }

        if(capacity==0){
            Node nodeToRemove = tail.prev;
            map.remove(nodeToRemove.key);
            remove(nodeToRemove);
            capacity++;
        }

        Node node = new Node(key,value);
        map.put(key,node);
        addToFront(node);
        capacity--;
    }

    public void addToFront(Node n){
        Node tmp = head.next;
        head.next=n;
        n.prev=head;
        n.next=tmp;
        tmp.prev=n;
    }

    public void remove(Node n){
        if(n==null){
            return;
        }
        
        Node prev = n.prev;
        Node next = n.next;

        if(prev!=null && next!=null){
            prev.next=next;
            next.prev=prev;
        }
    }
}

class Node{
    int key;
    int value;
    Node next;
    Node prev;

    Node(int k,int v){
        key=k;
        value=v;
        next=null;
        prev=null;
    }
}
