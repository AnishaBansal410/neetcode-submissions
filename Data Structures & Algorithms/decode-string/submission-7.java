class Solution {
    public String decodeString(String s) {
        Stack<String> stringSt = new Stack<>();
        Stack<Integer> countSt = new Stack<>();

        int ct = 0;
        StringBuilder sb = new StringBuilder();

        for(char c : s.toCharArray()){
            if(Character.isDigit(c)){
                ct = ct*10 + (c-'0');
            }

            else if(c=='['){
                stringSt.push(sb.toString());
                countSt.push(ct);

                ct = 0;
                sb = new StringBuilder();
            }

            else if(c==']'){
                String tmp = sb.toString();
                sb = new StringBuilder(stringSt.pop());

                int size = countSt.pop();

                for(int i=0;i<size;i++){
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