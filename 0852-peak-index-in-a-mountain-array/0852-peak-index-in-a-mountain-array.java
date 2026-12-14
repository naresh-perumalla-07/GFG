class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int ans = -1;
        int start = 0;
        int end = arr.length - 1;
        int max = arr[0];
        while(start <= end){
            int mid = start + (end - start) / 2;
            if(arr[mid] <= arr[mid + 1]){
                max = arr[mid + 1];
                ans = mid + 1;
                start = mid + 1;
            }
            else{
                max = arr[mid];
                ans = mid;
                end = mid - 1;
            }
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna