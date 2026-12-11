class TimeMap {
    HashMap<String,List<Pair>> map;

    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        map.computeIfAbsent(key,k->new ArrayList<>()).add(new Pair(value,timestamp));
    }
    
    public String get(String key, int timestamp) {
        if(!map.containsKey(key)){
            return "";
        }

        List<Pair> list = map.get(key);

        int st=0,end=list.size()-1;

        int ans=-1;

        while(st<=end){
            int mid=st+(end-st)/2;

            if(list.get(mid).time==timestamp){
                return list.get(mid).val;
            }

            if(list.get(mid).time<timestamp){
                ans=mid;
                st=mid+1;
            }
            else{
                end=mid-1;
            }
        }

        return ans==-1 ? "" : list.get(ans).val;
    }
}

class Pair{
    String val;
    int time;

    Pair(String v,int t){
        val=v;
        time=t;
    }
}
