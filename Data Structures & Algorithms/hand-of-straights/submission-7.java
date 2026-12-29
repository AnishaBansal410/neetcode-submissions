class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i:hand){
            map.put(i,map.getOrDefault(i,0)+1);
        }

        Arrays.sort(hand);

        for(int i=0;i<hand.length;i++){
            if(!map.containsKey(hand[i])){
                continue;
            }
            if(map.get(hand[i])!=0){
                for(int j=hand[i];j<hand[i]+groupSize;j++){
                    if(!map.containsKey(j)){
                        return false;
                    }
                    map.put(j,map.get(j)-1);
                    if(map.get(j)==0){
                        map.remove(j);
                    }
                }
            }
        }

        return true;
    }
}
