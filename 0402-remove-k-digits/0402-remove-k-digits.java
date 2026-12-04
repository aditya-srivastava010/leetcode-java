
class Solution {
    public String removeKdigits(String num, int k) {
        Deque<Character> st = new ArrayDeque<>();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < num.length(); i++) {
            char ch = num.charAt(i);

            while (!st.isEmpty() && st.peek() > ch && k > 0) {
                st.pop();
                k--;
            }

            st.push(ch);
        }

        while (k > 0 && !st.isEmpty()) {
            st.pop();
            k--;
        }

        while (!st.isEmpty()) {
            sb.append(st.pop());
        }

        sb.reverse();

        int idx = 0;

        while (idx < sb.length() && sb.charAt(idx) == '0') {
            idx++;
        }
        String res = sb.substring(idx);
        return res.length() == 0 ? "0" : res;
    }
}
