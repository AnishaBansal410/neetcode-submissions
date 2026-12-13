class LFUCache {

    HashMap<Integer,Node> map;
    HashMap<Integer,DoublyLinkedList> freqMap;
    Node head;
    Node tail;
    int cap;
    int minFreq;

    public LFUCache(int capacity) {
        map = new HashMap<>();
        freqMap = new HashMap<>();
        head = new Node(0,0);
        tail = new Node(0,0);

        head.next=tail;
        tail.prev=head;

        this.cap = capacity;

        this.minFreq = 0;
    }
    
    public int get(int key) {
        if(!map.containsKey(key)){
            return -1;
        }

        updateFrequency(map.get(key));

        return map.get(key).value;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            Node n = map.get(key);
            updateFrequency(n);
            n.value = value;
            return;
        }

        if(cap==0){
            DoublyLinkedList list = freqMap.get(minFreq);
            Node n = list.tail.prev;
            list.remove(n);
            map.remove(n.key);
            cap++;
        }

        Node n = new Node(key,value);

        freqMap.computeIfAbsent(1, k -> new DoublyLinkedList()).add(n);

        map.put(key,n);
        minFreq = 1;
        cap--;
    }

    public void updateFrequency(Node n){
        int freq = n.freq;

        DoublyLinkedList curr = freqMap.get(freq);

        curr.remove(n);
        n.freq++;

        freqMap.computeIfAbsent(n.freq,k-> new DoublyLinkedList()).add(n);

        if(freq==minFreq && curr.isEmpty()){
            minFreq++;
        }
    }
}

class DoublyLinkedList{
    Node head;
    Node tail;
    int size;

    public DoublyLinkedList(){
        head = new Node(0,0);
        tail = new Node(0,0);
        head.next=tail;
        tail.prev=head;
        size=0;
    }

    public void add(Node n){
        Node tmp = head.next;

        head.next=n;
        n.prev=head;
        n.next=tmp;
        tmp.prev=n;

        size++;
    }

    public void remove(Node n){
        if(n==null){
            return;
        }

        Node prev = n.prev;
        Node next = n.next;

        if(next!=null){
            next.prev = prev;
        }

        if(prev!=null){
            prev.next = next;
        }

        size--;
    }

    public int size(){
        return this.size;
    }

    public boolean isEmpty(){
        return this.size==0;
    }
}

class Node{
    int key;
    int value;
    int freq;

    Node next;
    Node prev;

    Node(int k,int v){
        this.key = k;
        this.value = v;
        this.freq = 1;
    }
}

/**
 * Your LFUCache object will be instantiated and called as such:
 * LFUCache obj = new LFUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */