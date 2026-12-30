class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashMap<String, Integer> map = new LinkedHashMap<>();

        for (String str : arr) {
            map.put(str, map.getOrDefault(str, 0) + 1);
        }

        List<String> pos = new ArrayList<>();

        for (Map.Entry<String, Integer> mp : map.entrySet()) {
            if (mp.getValue() == 1) {
                pos.add(mp.getKey());
            }
        }

        return pos.size() < k ? "" : pos.get(k - 1);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna