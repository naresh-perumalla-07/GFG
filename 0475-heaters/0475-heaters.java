class Solution {
    public int findRadius(final int[] houses, final int[] heaters) {
        Arrays.sort(houses);
        Arrays.sort(heaters);

        int ans = 0, i = 0;
        for(int house : houses) {
            while(i + 1 < heaters.length && house - heaters[i] > heaters[i + 1] - house)
                i++;
            ans = Math.max(ans, Math.abs(heaters[i] - house));
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna