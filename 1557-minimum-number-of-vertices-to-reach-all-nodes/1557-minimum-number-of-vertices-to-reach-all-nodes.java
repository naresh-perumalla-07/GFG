class Solution {
   public List<Integer> findSmallestSetOfVertices(int n, List<List<Integer>> edges) {
        int[] indeg = new int[n];
        
        for(List<Integer> list: edges){
            indeg[list.get(1)]++;
        }
        
        List<Integer> ans = new ArrayList<>();
        for(int i=0; i<n; i++){
            if(indeg[i] == 0){
                ans.add(i);
            }
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna