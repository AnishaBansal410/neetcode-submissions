class Solution {
    public String decodeString(String s) {
        Stack<String> stringStack = new Stack<>();
        Stack<Integer> countStack = new Stack<>();

        StringBuilder sb = new StringBuilder();
        int k=0;

        for(char c:s.toCharArray()){
            if(Character.isDigit(c)){
                k = k*10+(c-'0');
            }

            else if(c=='['){
                stringStack.push(sb.toString());
                countStack.push(k);
                k=0;
                sb=new StringBuilder();
            }

            else if(c==']'){
                int ct = countStack.pop();
                String curr = sb.toString();
                sb = new StringBuilder(stringStack.pop());
                for(int i=0;i<ct;i++){
                    sb.append(curr);
                }
            }
            
            else{
                sb.append(c);
            }
        }

        return sb.toString();
    }
}