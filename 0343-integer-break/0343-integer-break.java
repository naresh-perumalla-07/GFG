class Solution {
    public int integerBreak(int n) {

        if(n==2)
            return 1;
        if(n==3)
            return 2;
        int prod =1;
        while(n>4)
        {
            prod*=3;
            n-=3;
        }
        prod*=n;
        
        return prod;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna