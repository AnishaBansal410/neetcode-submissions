class Solution {

    int count=0;

    public int countSubstrings(String s) {
        for(int i=0;i<s.length();i++){
            substrings(s,i,i);
            substrings(s,i,i+1);
        }

        return count;
    }

    public void substrings(String s,int i,int j){
        while(i>=0 && j<s.length()){
            if(s.charAt(i)!=s.charAt(j)){
                break;
            }
            i--;
            j++;
            count++;
        }
    }
}
