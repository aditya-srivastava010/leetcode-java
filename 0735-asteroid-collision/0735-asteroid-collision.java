
class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> st = new ArrayDeque<>();

        for (int ast : asteroids) {

            if (ast > 0) {
                st.push(ast);
            } 
            else {
                boolean destroy = false;

                while (!st.isEmpty() && st.peek() > 0) {

                    if (st.peek() < -ast) {
                        st.pop();
                    } 
                    else if (st.peek() > -ast) {
                        destroy = true;
                        break;
                    } 
                    else {
                        st.pop();
                        destroy = true;
                        break;
                    }
                }

                if (!destroy) {
                    st.push(ast);
                }
            }
        }

        int[] ans = new int[st.size()];

        for (int i = st.size() - 1; i >= 0; i--) {
            ans[i] = st.pop();
        }

        return ans;
    }
}
