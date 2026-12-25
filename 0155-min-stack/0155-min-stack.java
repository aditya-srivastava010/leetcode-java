class MinStack {
    Deque<Integer> st;
    Deque<Integer> minst;

    public MinStack() {
        st = new ArrayDeque<>();
        minst = new ArrayDeque<>();
    }

    public void push(int value) {
        if (st.isEmpty()) {
            st.push(value);
            minst.push(value);
            return;
        }
        st.push(value);
        if (value <= minst.peek()) {
            minst.push(value);
        }
    }

    public void pop() {
        if (st.isEmpty()) {
            return;
        }
        int val = st.pop();
        if (val == minst.peek()) {
            minst.pop();
        }
    }

    public int top() {
        if(st.isEmpty()){
            return -1;
        }
        return st.peek();
    }
    public int getMin() {
        if(st.isEmpty()){
            return -1;
        }
        return minst.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */