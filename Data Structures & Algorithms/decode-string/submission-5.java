class Solution {
    public String decodeString(String s) {
        Stack<String> stringStack = new Stack<>();
        Stack<Integer> countStack = new Stack<>();

        int k=0;
        StringBuilder sb = new StringBuilder();

        for(char c:s.toCharArray()){
            if(Character.isDigit(c)){
                k=k*10+(c-'0');
            }
            else if(c=='['){
                stringStack.push(sb.toString());
                countStack.push(k);
                sb=new StringBuilder();
                k=0;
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