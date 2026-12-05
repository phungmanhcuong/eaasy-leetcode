class Cashier {
    private final int n;
    private final int discount;
    private final Map<Integer, Integer> price = new HashMap<>();
    private int customers = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for (int i = 0; i < products.length; i++) {
            price.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        customers++;
        double total = 0;
        for (int i = 0; i < product.length; i++) {
            total += (double) price.get(product[i]) * amount[i];
        }
        if (customers % n == 0) {
            total -= total * discount / 100.0; // every n-th customer gets the discount
        }
        return total;
    }
}
