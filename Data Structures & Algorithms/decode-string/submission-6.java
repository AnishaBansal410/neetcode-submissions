class Solution {
    public String decodeString(String s) {
        Stack<String> stringSt = new Stack<>();
        Stack<Integer> countSt = new Stack<>();

        StringBuilder sb = new StringBuilder();
        int ct=0;

        for(char c : s.toCharArray()){
            if(Character.isDigit(c)){
                ct = ct*10+(c-'0');
            }
            else if(c=='['){
                stringSt.push(sb.toString());
                countSt.push(ct);

                sb = new StringBuilder();
                ct = 0;
            }
            else if(c==']'){
                String tmp = sb.toString();
                int currCt = countSt.pop();
                sb = new StringBuilder(stringSt.pop());

                for(int i=0;i<currCt;i++){
                    sb.append(tmp);
                }
            }
            else{
                sb.append(c);
            }
        }

        return sb.toString();
    }
}