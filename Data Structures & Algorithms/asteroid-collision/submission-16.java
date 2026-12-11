class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st = new Stack<>();

        for(int asteroid : asteroids){
            if(asteroid>0){
                st.push(asteroid);
                continue;
            }
            if(!st.isEmpty() && st.peek()<0){
                st.push(asteroid);
                continue;
            }

            boolean dead=false;

            while(!st.isEmpty() && st.peek()>0 && !dead){
                if(st.peek()<Math.abs(asteroid)){
                    st.pop();
                }
                else if(st.peek()==Math.abs(asteroid)){
                    st.pop();
                    dead=true;
                }
                else{
                    dead=true;
                }
            }

            if(!dead){
                st.push(asteroid);
            }
        }

        int[] ans = new int[st.size()];
        int i=st.size()-1;

        while(i>=0){
            ans[i--]=st.pop();
        }

        return ans;
    }
}