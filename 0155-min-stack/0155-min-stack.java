class MinStack {

    Stack<Integer> s = new Stack<>();       // Normal Stack
    Stack<Integer> minSt = new Stack<>();   // Min Stack

    public void push(int val) {
        s.push(val);

        if (minSt.isEmpty() || val <= minSt.peek()) {
            minSt.push(val);
        }
    }

    public void pop() {
        if (s.peek().equals(minSt.peek())) {
            minSt.pop();
        }
        s.pop();
    }

    public int top() {
        return s.isEmpty() ? -1 : s.peek();
    }

    public int getMin() {
        return minSt.isEmpty() ? -1 : minSt.peek();
    }
}