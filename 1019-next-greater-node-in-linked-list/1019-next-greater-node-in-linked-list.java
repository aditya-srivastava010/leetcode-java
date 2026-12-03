class Solution {
    public int[] nextLargerNodes(ListNode head) {
        ArrayList<Integer> arr = new ArrayList<>();
        Deque<Integer> st = new ArrayDeque<>();
        ListNode temp = head;
        while (temp != null) {
            arr.add(temp.val);
            temp = temp.next;
        }
        int n = arr.size();
        int ans[] = new int[n];
        for (int i = 0; i < n; i++) {
            int cur = arr.get(i);
            while (!st.isEmpty() && cur > arr.get(st.peek())) {
                int prev = st.pop();
                ans[prev] = cur;
            }
            st.push(i);
        }

        return ans;
    }
}