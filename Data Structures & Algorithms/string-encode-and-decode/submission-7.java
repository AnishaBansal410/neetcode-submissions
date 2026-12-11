class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();

        for(String s : strs){
            sb.append(String.valueOf(s.length())).append("#").append(s);
        }

        return sb.toString();
    }

    public List<String> decode(String str) {

        List<String> ans = new ArrayList<>();

        int i=0;

        while(i<str.length()){
            StringBuilder sb = new StringBuilder();
            while(i<str.length() && str.charAt(i)!='#'){
                sb.append(str.charAt(i));
                i++;
            }
            int len = Integer.parseInt(sb.toString());

            i++; 

            String tmp = str.substring(i,i+len);
            ans.add(tmp);
            i=i+len;
        }

        return ans;
    }
}
