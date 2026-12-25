class MinStack {

    Stack<Integer> s = new Stack<>();
    Stack<Integer> st = new Stack<>();

    // Push operation
    public void push(int val) {
        s.push(val);

        if (st.isEmpty() || val <= st.peek()) {
            st.push(val);
        }
    }

    // Pop operation
    public void pop() {
        if (s.isEmpty()) return;

        if (s.peek().equals(st.peek())) {
            st.pop();
        }

        s.pop();
    }

    // Get top element
    public int top() {
        if (s.isEmpty()) return -1;

        return s.peek();
    }

    // Get minimum element
    public int getMin() {
        if (st.isEmpty()) return -1;

        return st.peek();
    }
}