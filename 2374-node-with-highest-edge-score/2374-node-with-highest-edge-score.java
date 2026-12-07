class Solution {
        public int edgeScore(int[] edges) {
        int n = edges.length;
        int ans = 0;
        long[] scores = new long[n];
        
        for (int src = 0; src < n; ++src) {
            scores[edges[src]] += src;
        }
        for (int i = 0; i < n; ++i) {
            if (scores[i] > scores[ans]) {
                ans = i;
            }
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna