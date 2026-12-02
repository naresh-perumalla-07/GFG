class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        char[] arr = s.toCharArray();
        int n = arr.length;

        int[] p = new int[n];

        for (int i = 0; i < n; i++) {

            p[i] = i;
        }

        for (List<Integer> pair : pairs) {
            int a = pair.get(0);
            int b = pair.get(1);

            int[] g1 = getP(a, p);
            int[] g2 = getP(b, p);

            if (g1[1] > g2[1]) {
                p[g2[0]] = p[g1[0]];
            } else {
                p[g1[0]] = p[g2[0]];
            }
        }

        Map<Integer, List<Integer>> gMap = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int p1 = getP(i, p)[0];

            List<Integer> list =gMap.getOrDefault(p1, new ArrayList<>());

            list.add(i);
            gMap.put(p1, list);
        }

        for (List<Integer> list : gMap.values()) {
            int m = list.size();

            List<Character> l = new ArrayList<>(m);

            for (int i : list) {
                l.add(arr[i]);
            }

            Collections.sort(l);

            for (int i = 0; i < m; i++) {
                arr[list.get(i)] = l.get(i);
            }
        }

        return new String(arr);
    }

    private int[] getP(int idx, int[] p) {
        int ans = idx;
        int h = 1;

        while (p[idx] != idx) {
            idx = p[idx];
            h++;
        }

        return new int[] { idx, h };
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna