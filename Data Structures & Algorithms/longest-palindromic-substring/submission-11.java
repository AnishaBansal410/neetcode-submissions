class Solution {
    String ans = "";

    public String longestPalindrome(String s) {
        for(int i=0;i<s.length();i++){
            substringLen(s,i,i);
            substringLen(s,i,i+1);
        }

        return ans;
    }

    public void substringLen(String s,int i,int j){
        while(i>=0 && j<s.length()){
            if(s.charAt(i)!=s.charAt(j)){
                break;
            }
            i--;
            j++;
        }

        if(j-i-1>ans.length()){
            ans = s.substring(i+1,j);
        }
    }
}
