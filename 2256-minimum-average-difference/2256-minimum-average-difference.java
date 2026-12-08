class Solution {
    public int minimumAverageDifference(int[] nums) {
        long pcurr = 0;
        int n = nums.length;
        long total = 0;
        long res = Long.MAX_VALUE;
        int idx = -1;

        for (int num : nums) {
            total += num;
        }

        for (int i = 0; i < n; i++) {
            pcurr += nums[i];

            long rest = (i == n - 1) ? 0 : (total - pcurr) / (n - i - 1);

            long avg_diff = Math.abs(pcurr / (i + 1) - rest);

            if (avg_diff < res) {
                res = avg_diff;
                idx = i;
            }

            if (res == 0) {
                return idx;
            }
        }

        return idx;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna