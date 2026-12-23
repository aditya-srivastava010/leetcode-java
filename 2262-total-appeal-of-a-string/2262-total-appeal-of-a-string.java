
class Solution {
    public long appealSum(String s) {
        int n = s.length();
        long ans = 0;

        int[] last = new int[26];
        Arrays.fill(last, -1);

        long curr = 0;

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            curr += i - last[ch - 'a'];

            ans += curr;

            last[ch - 'a'] = i;
        }

        return ans;
    }
}
