class MinStack {
    Stack<Integer> st;
    Stack<Integer> minSt;

    public MinStack() {
        st = new Stack<>();
        minSt = new Stack<>();
    }
    
    public void push(int val) {
        st.push(val);
        if(minSt.isEmpty()){
            minSt.push(val);
        }
        else{
            if(minSt.peek()<val){
                minSt.push(minSt.peek());
            }
            else{
                minSt.push(val);
            }
        }
    }
    
    public void pop() {
        if(st.isEmpty()){
            return;
        }
        st.pop();
        minSt.pop();
    }
    
    public int top() {
        if(!st.isEmpty()){
            return st.peek();
        }
        return -1;
    }
    
    public int getMin() {
        if(!minSt.isEmpty()){
            return minSt.peek();
        }
        return -1;
    }
}
