class Cashier {
    private int n;
    private int discnt;
    private int cnt;
    private Map<Integer, Integer> price;

    public Cashier(int n, int discnt, int[] products, int[] prices) {
        this.n = n;
        this.discnt = discnt;
        this.cnt = 0;
        this.price = new HashMap<>();

        for (int i = 0; i < products.length; i++) {
            price.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {

        double total = 0;
        cnt++;

        for (int i = 0; i < product.length; i++) {
            total += price.get(product[i]) * amount[i];
        }

        if (cnt % n == 0) {
            total = total * (100 - discnt) / 100.0;
        }

        return total;
    }
}


/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna