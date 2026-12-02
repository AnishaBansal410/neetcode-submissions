class Solution {
    public String decodeString(String s) {
        Stack<String> stringStack = new Stack<>();
        Stack<Integer> countStack = new Stack<>();

        StringBuilder sb = new StringBuilder();
        int k=0;

        for(char c : s.toCharArray()){
            if(c=='['){
                countStack.push(k);
                stringStack.push(sb.toString());
                k=0;
                sb = new StringBuilder();
            }

            else if(Character.isDigit(c)){
                k=k*10+(c-'0');
            }

            else if(c==']'){
                String tmp = sb.toString();
                sb = new StringBuilder(stringStack.pop());
                int ct = countStack.pop();
                for(int i=0;i<ct;i++){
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