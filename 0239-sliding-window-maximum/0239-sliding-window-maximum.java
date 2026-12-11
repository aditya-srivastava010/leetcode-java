
class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> dq = new ArrayDeque<>();
        int n = nums.length;
        int ans[] = new int[n - k + 1];
        int ansi = 0;
        // First window
        for (int i = 0; i < k; i++) {
            while (!dq.isEmpty() && nums[dq.peekLast()] < nums[i]) {
                dq.pollLast();
            }

            dq.offerLast(i);
        }
        ans[ansi] = nums[dq.peekFirst()];
        ansi++;
        for (int i = k; i < n; i++) {
            // Remove elements outside the window
            while (!dq.isEmpty() && dq.peekFirst() <= i - k) {
                dq.pollFirst();
            }
            while (!dq.isEmpty() && nums[dq.peekLast()] < nums[i]) {
                dq.pollLast();
            }
            dq.offerLast(i);
            ans[ansi] = nums[dq.peekFirst()];
            ansi++;
        }
        return ans;
    }
}
