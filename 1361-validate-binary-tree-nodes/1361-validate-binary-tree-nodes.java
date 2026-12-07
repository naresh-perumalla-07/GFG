class Solution {
    public boolean validateBinaryTreeNodes(int n, int[] leftChild, int[] rightChild) {

        List<List<Integer>> g = new ArrayList<>();

        for (int i = 0; i < n; i++) g.add(new ArrayList<>());
        int[] indeg = new int[n];
        int edgeCnt = 0;
        for (int i = 0; i < n; i++) {
            if (leftChild[i] != -1) {
                g.get(i).add(leftChild[i]);
                indeg[leftChild[i]]++;
                edgeCnt++;
            }
            if (rightChild[i] != -1) {
                g.get(i).add(rightChild[i]);
                indeg[rightChild[i]]++;
                edgeCnt++;
            }
        }
        if (edgeCnt != n - 1) return false;
        Deque<Integer> q = new ArrayDeque<>();
        int visitedNodes = 0;
        for (int i = 0; i < n; i++) {
            if (indeg[i] >= 2) return false;
            if (indeg[i] == 0) {
                q.offer(i);
                visitedNodes++;
            }
        }
        while (!q.isEmpty()) {
            int node = q.poll();
            for (int child : g.get(node)) {
                indeg[child]--;
                if (indeg[child] == 0) {
                    q.offer(child);
                    visitedNodes++;
                }
            }
        }
        return visitedNodes == n;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna