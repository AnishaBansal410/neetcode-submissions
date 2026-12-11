class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st = new Stack<>();
        for(String s:operations){
            if(s.equals("+")){
                if(st.size()<2){
                    continue;
                }
                int first=st.pop();
                int second=st.pop();
                st.push(second);
                st.push(first);
                st.push(first+second);
            }

            else if(s.equals("D")){
                if(!st.isEmpty()){
                    st.push(st.peek()*2);
                }
            }

            else if(s.equals("C")){
                if(!st.isEmpty()){
                    st.pop();
                }
            }
            else{
                st.push(Integer.parseInt(s));
            }
        }

        int sum=0;
        while(!st.isEmpty()){
            sum+=st.pop();
        }

        return sum;
    }
}