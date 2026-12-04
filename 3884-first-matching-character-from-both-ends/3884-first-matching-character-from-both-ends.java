class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
        int cnt=-1;

        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            
                if(ch==s.charAt(n-i-1)){
                    cnt=i;
                    break;
                }

            
        }
        return cnt;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna