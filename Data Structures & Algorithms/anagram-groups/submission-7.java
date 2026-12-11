class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> map = new HashMap<>();

        for(String s : strs){
            char[] arr = s.toCharArray();

            Arrays.sort(arr);

            String tmp = String.valueOf(arr);

            map.computeIfAbsent(tmp,k->new ArrayList<>()).add(s);
        }

        List<List<String>> ans = new ArrayList<>();

        for(List<String> list : map.values()){
            ans.add(list);
        }

        return ans;
    }
}
