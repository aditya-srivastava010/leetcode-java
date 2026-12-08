
class Solution {

    static void findprevsmaller(int heights[], int prev[]) {
        Deque<Integer> st = new ArrayDeque<>();

        for (int i = 0; i < heights.length; i++) {

            while (!st.isEmpty() &&
                    heights[st.peek()] >= heights[i]) {
                st.pop();
            }

            if (st.isEmpty()) {
                prev[i] = -1;
            } else {
                prev[i] = st.peek();
            }

            st.push(i);
        }
    }

    static void findnextsmaller(int heights[], int next[]) {
        Deque<Integer> st = new ArrayDeque<>();

        for (int i = heights.length - 1; i >= 0; i--) {

            while (!st.isEmpty() &&
                    heights[st.peek()] >= heights[i]) {
                st.pop();
            }

            if (st.isEmpty()) {
                next[i] = heights.length;
            } else {
                next[i] = st.peek();
            }

            st.push(i);
        }
    }

    public int largestRectangleArea(int[] heights) {

        int n = heights.length;

        int prev[] = new int[n];
        int next[] = new int[n];

        findprevsmaller(heights, prev);
        findnextsmaller(heights, next);

        int maxarea = 0;

        for (int i = 0; i < n; i++) {

            int height = heights[i];

            int width = next[i] - prev[i] - 1;

            int area = height * width;

            maxarea = Math.max(maxarea, area);
        }

        return maxarea;
    }

    public int maximalRectangle(char[][] matrix) {

        if (matrix.length == 0) {
            return 0;
        }

        int row = matrix.length;
        int cols = matrix[0].length;

        int[] height = new int[cols];

        int max = 0;

        for (int i = 0; i < row; i++) {

            for (int j = 0; j < cols; j++) {

                if (matrix[i][j] == '1') {
                    height[j]++;
                } else {
                    height[j] = 0;
                }
            }

            int area = largestRectangleArea(height);

            max = Math.max(max, area);
        }

        return max;
    }
}
