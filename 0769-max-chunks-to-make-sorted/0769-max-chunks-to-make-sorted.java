class Solution {
    public int maxChunksToSorted(int[] arr) {
        int sum=0;
        int perm=0;
        int count=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            perm+=i;
            if(sum==perm){
                count++;
            }
        }
        return count;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna