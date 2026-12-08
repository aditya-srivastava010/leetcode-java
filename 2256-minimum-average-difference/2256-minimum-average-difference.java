
class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;
        long pref[] = new long[n];

        pref[0] = nums[0];

        for (int i = 1; i < n; i++) {
            pref[i] = pref[i - 1] + nums[i];
        }

        long min = Long.MAX_VALUE;
        int ans = 0;

        for (int i = 0; i < n; i++) {

            long leftSum = pref[i];
            long leftAvg = leftSum / (i + 1);

            long rightSum = pref[n - 1] - pref[i];

            long rightAvg = 0;

            if (i != n - 1) {
                rightAvg = rightSum / (n - i - 1);
            }

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < min) {
                min = diff;
                ans = i;
            }
        }

        return ans;
    }
}
