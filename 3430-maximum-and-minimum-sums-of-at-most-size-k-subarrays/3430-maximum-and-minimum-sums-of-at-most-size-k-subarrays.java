
class Solution {

    long count(int left, int right, int k) {

        int a = Math.min(left, k);
        int b = Math.min(right, k);

        int full = Math.min(a, k - b + 1);

        long ans = (long) full * b;

        long remaining = a - full;

        ans += remaining * (k + 1);
        ans -= remaining * (full + 1 + a) / 2;

        return ans;
    }

    public long minMaxSubarraySum(int[] nums, int k) {

        int n = nums.length;

        int prevMax[] = new int[n];
        int nextMax[] = new int[n];

        int prevMin[] = new int[n];
        int nextMin[] = new int[n];

        Deque<Integer> st = new ArrayDeque<>();

        // Previous Greater Element
        for (int i = 0; i < n; i++) {

            while (!st.isEmpty() &&
                   nums[st.peek()] <= nums[i]) {
                st.pop();
            }

            prevMax[i] = st.isEmpty() ? -1 : st.peek();

            st.push(i);
        }

        st.clear();

        // Next Greater or Equal Element
        for (int i = n - 1; i >= 0; i--) {

            while (!st.isEmpty() &&
                   nums[st.peek()] < nums[i]) {
                st.pop();
            }

            nextMax[i] = st.isEmpty() ? n : st.peek();

            st.push(i);
        }

        st.clear();

        // Previous Smaller Element
        for (int i = 0; i < n; i++) {

            while (!st.isEmpty() &&
                   nums[st.peek()] >= nums[i]) {
                st.pop();
            }

            prevMin[i] = st.isEmpty() ? -1 : st.peek();

            st.push(i);
        }

        st.clear();

        // Next Smaller or Equal Element
        for (int i = n - 1; i >= 0; i--) {

            while (!st.isEmpty() &&
                   nums[st.peek()] > nums[i]) {
                st.pop();
            }

            nextMin[i] = st.isEmpty() ? n : st.peek();

            st.push(i);
        }

        long totalsum = 0;

        for (int i = 0; i < n; i++) {

            int leftMax = i - prevMax[i];
            int rightMax = nextMax[i] - i;

            int leftMin = i - prevMin[i];
            int rightMin = nextMin[i] - i;

            long maxCount = count(leftMax, rightMax, k);
            long minCount = count(leftMin, rightMin, k);

            totalsum += (long) nums[i] * maxCount;
            totalsum += (long) nums[i] * minCount;
        }

        return totalsum;
    }
}
