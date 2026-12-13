class Solution {

    List<String> ans = new ArrayList<>();
    HashSet<String> dict = new HashSet<>();

    public List<String> wordBreak(String s, List<String> wordDict) {
        for(String st : wordDict){
            dict.add(st);
        }

        backtrack(s,0,new StringBuilder());
        return ans;
    }

    public void backtrack(String s, int idx,StringBuilder sb){
        if(idx==s.length()){
            ans.add(sb.deleteCharAt(sb.length()-1).toString());
            return;
        }

        StringBuilder curr = new StringBuilder();

        for(int i=idx;i<s.length();i++){
            curr.append(s.charAt(i));
            if(dict.contains(curr.toString())){
                int len = sb.length();
                sb.append(curr.toString()).append(" ");
                backtrack(s,i+1,sb);
                sb.setLength(len);
            }
        }
    }
}