
class FreqStack {
    HashMap<Integer, Integer> freq;
    HashMap<Integer, Deque<Integer>> map;

    int maxFreq = 0;

    public FreqStack() {
        freq = new HashMap<>();
        map = new HashMap<>();
    }

    public void push(int val) {
        int f = freq.getOrDefault(val, 0) + 1;

        freq.put(val, f);

        maxFreq = Math.max(f, maxFreq);

        map.putIfAbsent(f, new ArrayDeque<>());

        map.get(f).push(val);
    }

    public int pop() {
        int val = map.get(maxFreq).pop();

        freq.put(val, freq.get(val) - 1);

        if (map.get(maxFreq).isEmpty()) {
            maxFreq--;
        }
        return val;
    }
}
