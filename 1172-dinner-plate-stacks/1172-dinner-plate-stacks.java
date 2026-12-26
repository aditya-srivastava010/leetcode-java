
class DinnerPlates {
    int cap;
    TreeSet<Integer> avail;
    ArrayList<Deque<Integer>> st;

    public DinnerPlates(int capacity) {
        cap = capacity;
        avail = new TreeSet<>();
        st = new ArrayList<>();
    }

    public void push(int val) {
        if (avail.isEmpty()) {
            st.add(new ArrayDeque<>());
            avail.add(st.size() - 1);
        }

        int idx = avail.first();

        st.get(idx).push(val);

        if (st.get(idx).size() == cap) {
            avail.remove(idx);
        }
    }

    public int pop() {
        while (!st.isEmpty() && st.get(st.size() - 1).isEmpty()) {
            int last = st.size() - 1;
            st.remove(last);
            avail.remove(last);
        }

        if (st.isEmpty()) {
            return -1;
        }

        return popAtStack(st.size() - 1);
    }

    public int popAtStack(int index) {
        if (index < 0 || index >= st.size() || st.get(index).isEmpty()) {
            return -1;
        }

        int val = st.get(index).pop();

        avail.add(index);

        return val;
    }
}
