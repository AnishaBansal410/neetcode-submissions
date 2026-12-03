class Solution {
    List<String> ans = new ArrayList<>();

    public List<String> generateParenthesis(int n) {
        backtrack(n,n,n,new StringBuilder());
        return ans;
    }

    public void backtrack(int n,int open,int closed,StringBuilder sb){
        if(sb.length()==2*n){
            ans.add(sb.toString());
            return;
        }

        if(open>0){
            sb.append("(");
            backtrack(n,open-1,closed,sb);
            sb.deleteCharAt(sb.length()-1);
        }

        if(closed>open){
            sb.append(")");
            backtrack(n,open,closed-1,sb);
            sb.deleteCharAt(sb.length()-1);            
        }
    }
}
