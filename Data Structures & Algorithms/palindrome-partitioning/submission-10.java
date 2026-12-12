class Solution {
    List<List<String>> ans = new ArrayList<>();
    boolean[][] dp;

    public List<List<String>> partition(String s) {
        dp = new boolean[s.length()][s.length()];

        for(int i=0;i<s.length();i++){
            for(int j=i;j<s.length();j++){
                if(isPalindrome(s,i,j)){
                    dp[i][j]=true;
                }
            }
        }

        backtrack(s,new ArrayList<>(),0);
        return ans;
    }

    public void backtrack(String s,List<String> tmp,int idx){
        if(idx==s.length()){
            ans.add(new ArrayList<>(tmp));
            return;
        }

        StringBuilder sb = new StringBuilder();

        for(int i=idx;i<s.length();i++){
            sb.append(s.charAt(i));

            if(dp[idx][i]){
                tmp.add(sb.toString());
                backtrack(s,tmp,i+1);
                tmp.remove(tmp.size()-1);
            }
        }
    }

    public boolean isPalindrome(String s,int i,int j){
        while(i<=j && s.charAt(i)==s.charAt(j)){
            i++;
            j--;
        }

        return i>j;
    }
}
