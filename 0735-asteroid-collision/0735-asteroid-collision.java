class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> st = new ArrayDeque<>();
        for (int i = 0; i < asteroids.length; i++) {
            boolean alive = true;                
            while (alive && !st.isEmpty() && st.peek() > 0 && asteroids[i] < 0) {
                int top = st.peek();
                if (top < -asteroids[i]) {
                    st.pop();        
                } else if (top == -asteroids[i]) {
                    st.pop();           
                    alive = false;
                } else {
                    alive = false;     
                }
            }

            if (alive){
                st.push(asteroids[i]);
                }                 
        }

    
        int[] res = new int[st.size()];
        for (int i = res.length - 1; i >= 0; i--) {
            res[i] = st.pop();
        }
        return res;
    }
}