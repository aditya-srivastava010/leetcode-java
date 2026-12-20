class Solution {

    private int[] getNextSmallerLeft(int[] arr, int n) {
        int[] result = new int[n];
        Deque<Integer> st = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && arr[st.peek()] > arr[i])
                st.pop();

            result[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
        return result;
    }

    private int[] getNextSmallerRight(int[] arr, int n) {
        int[] result = new int[n];
        Deque<Integer> st = new ArrayDeque<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] >= arr[i])
                st.pop();

            result[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }
        return result;
    }

    private int[] getNextGreaterLeft(int[] arr, int n) {
        int[] result = new int[n];
        Deque<Integer> st = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && arr[st.peek()] < arr[i])
                st.pop();

            result[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
        return result;
    }

    private int[] getNextGreaterRight(int[] arr, int n) {
        int[] result = new int[n];
        Deque<Integer> st = new ArrayDeque<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] <= arr[i])
                st.pop();

            result[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }
        return result;
    }

    private long sumSubarrayMins(int[] arr, int n) {
        int[] nextSmallerLeft = getNextSmallerLeft(arr, n);
        int[] nextSmallerRight = getNextSmallerRight(arr, n);

        long sum = 0;

        for (int i = 0; i < n; i++) {
            long left = i - nextSmallerLeft[i];
            long right = nextSmallerRight[i] - i;

            sum += (long) arr[i] * left * right;
        }

        return sum;
    }

    private long sumSubarrayMaxs(int[] arr, int n) {
        int[] nextGreaterLeft = getNextGreaterLeft(arr, n);
        int[] nextGreaterRight = getNextGreaterRight(arr, n);

        long sum = 0;

        for (int i = 0; i < n; i++) {
            long left = i - nextGreaterLeft[i];
            long right = nextGreaterRight[i] - i;

            sum += (long) arr[i] * left * right;
        }

        return sum;
    }
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        return sumSubarrayMaxs(nums, n) - sumSubarrayMins(nums, n);
    }
}