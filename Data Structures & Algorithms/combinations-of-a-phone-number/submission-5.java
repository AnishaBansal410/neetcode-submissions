class Solution {
    String[] digitsToChar = {"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
    List<String> ans = new ArrayList<>();

    public List<String> letterCombinations(String digits) {
        if(digits.length()==0){
            return ans;
        }
        backtrack(new StringBuilder(),digits,0);
        return ans;
    }

    public void backtrack(StringBuilder sb,String digits,int idx){
        if(sb.length()==digits.length()){
            ans.add(sb.toString());
            return;
        }

        for(int i=idx;i<digits.length();i++){
            String curr = digitsToChar[digits.charAt(i)-'0'];

            for(char c:curr.toCharArray()){
                sb.append(c);
                backtrack(sb,digits,i+1);
                sb.deleteCharAt(sb.length()-1);
            }
        }
    }
}
