class Solution {
    public String reorganizeString(String s) {
        StringBuilder sb = new StringBuilder();
        HashMap<Character,Integer> map = new HashMap<>();

        for(char c : s.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b)->b.freq-a.freq);

        for(Map.Entry<Character,Integer> e : map.entrySet()){
            pq.offer(new Pair(e.getKey(),e.getValue()));
        }

        while(!pq.isEmpty()){
            Pair curr = pq.poll();

            if(sb.length()>=1 && sb.charAt(sb.length()-1)==curr.c){
                if(pq.isEmpty()){
                    return "";
                }
                Pair next = pq.poll();
                sb.append(next.c);
                next.freq--;
                if(next.freq>0){
                    pq.offer(next);
                }
                pq.offer(curr);
            }

            else{
                sb.append(curr.c);
                curr.freq--;
                if(curr.freq>0){
                    pq.offer(curr);
                }       
            }
        }

        return sb.toString();
    }
}

class Pair{
    char c;
    int freq;

    Pair(char c,int f){
        this.c=c;
        this.freq=f;
    }
}