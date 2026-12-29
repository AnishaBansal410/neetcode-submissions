class Solution {
    public List<Integer> partitionLabels(String s) {
        HashMap<Character,Integer> map = new HashMap<>();

        for(int i=0;i<s.length();i++){
            map.put(s.charAt(i),i);
        }

        List<Integer> ans = new ArrayList<>();

        int size=0;
        int farthest=0;

        for(int i=0;i<s.length();i++){
            farthest = Math.max(farthest,map.get(s.charAt(i)));
            size++;
            if(i==farthest){
                ans.add(size);
                size=0;
            }
        }

        return ans;
    }
}
