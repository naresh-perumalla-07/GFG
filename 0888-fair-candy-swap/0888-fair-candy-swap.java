class Solution {
    public int[] fairCandySwap(int[] a, int[] b) {
        int asum = 0 , bsum = 0;

        for(int num : a){
            asum += num;
        }

        HashSet<Integer> bobset = new HashSet<>();
        for(int num : b){
            bsum += num;
            bobset.add(num);
        }

        int diff = (bsum - asum)/2;

        for(int x : a){
            int target = x + diff;
            if(bobset.contains(target)){
                return new int[]{x, target};
            }
        }
        return new int[0];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna