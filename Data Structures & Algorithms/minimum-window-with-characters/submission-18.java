class Solution {
    public String minWindow(String s, String t) {
        if(t.length()>s.length()){
            return "";
        }

        // s = s.toLowerCase();
        // t = t.toLowerCase();

        String ans="";
        int required=0;

        int[] freqS = new int[128];
        int[] freqT = new int[128];

        for(int i=0;i<t.length();i++){
            if(freqT[t.charAt(i)-'A']==0){
                required++;
            }
            freqT[t.charAt(i)-'A']++;
        }

        int formed=0;

        int i=0,j=0;

        while(j<s.length()){
            freqS[s.charAt(j)-'A']++;

            if(freqS[s.charAt(j)-'A'] == freqT[s.charAt(j)-'A']){
                formed++;
            }

            while(i<=j && formed==required){
                if(ans==""){
                    ans=s.substring(i,j+1);
                }
                else if(ans.length()>j-i+1){
                    ans=s.substring(i,j+1);
                }

                if(freqT[s.charAt(i)-'A']==freqS[s.charAt(i)-'A']){
                    formed--;
                }
                freqS[s.charAt(i)-'A']--;
                i++;
            }

            j++;
        }

        return ans;
    }
}
