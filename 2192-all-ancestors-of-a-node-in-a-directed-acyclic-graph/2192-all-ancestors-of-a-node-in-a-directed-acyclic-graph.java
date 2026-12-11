class Solution {
    public List<List<Integer>> getAncestors(int n, int[][] edges) {
        int m = edges.length;

        List<Integer>[] map = new List[n];

        for (int[] edge : edges) {
            int a = edge[0], b = edge[1]; 

            if (map[b] == null) map[b] = new ArrayList<>();
            map[b].add(a);
        } 

        List<List<Integer>> list = new ArrayList<>();

        for (int i = 0; i < n; i++) list.add(dfs(i, n, map));
       
        return list;
    } 

    public List<Integer> dfs(int source, int n, List<Integer>[] map) {
        int[] nodes = new int[n];
        int top = -1;

        List<Integer> help = new ArrayList<>();

        boolean[] set = new boolean[n]; 

        nodes[++top] = source;
        set[source] = true; 

        while (top != -1) {
            int cur = nodes[top--];

            List<Integer> temp = map[cur];
            int len = temp == null ? 0 : temp.size(); 

            for (int i = 0; i < len; i++) {
                int f = temp.get(i);

                if (!set[f]) {
                    help.add(f);
                    nodes[++top] = f;
                    set[f] = true;
                }
            } 
        } 

        Collections.sort(help);

        return help;
    }
} 

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna