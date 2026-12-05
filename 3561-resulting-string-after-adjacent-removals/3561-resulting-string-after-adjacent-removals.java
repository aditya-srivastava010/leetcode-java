
import java.util.*;

class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        Deque<Character> st = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (!st.isEmpty() &&
                (Math.abs(st.peek() - ch) == 1 ||
                 Math.abs(st.peek() - ch) == 25)) {
                st.pop();
            }
            else {
                st.push(ch);
            }
        }
        while (!st.isEmpty()) {
            sb.append(st.pop());
        }

        return sb.reverse().toString();
    }
}