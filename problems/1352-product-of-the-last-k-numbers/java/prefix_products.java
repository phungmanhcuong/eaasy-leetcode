class ProductOfNumbers {
    private final List<Long> prefix = new ArrayList<>(); // products since the last zero; starts with 1

    public ProductOfNumbers() {
        prefix.add(1L);
    }

    public void add(int num) {
        if (num == 0) {
            prefix.clear(); // any window that reaches back past this zero has product 0
            prefix.add(1L);
        } else {
            prefix.add(prefix.get(prefix.size() - 1) * num);
        }
    }

    public int getProduct(int k) {
        int n = prefix.size();
        if (k >= n) {
            return 0; // the last k numbers include the zero
        }
        return (int) (prefix.get(n - 1) / prefix.get(n - 1 - k));
    }
}
