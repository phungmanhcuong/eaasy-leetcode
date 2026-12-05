class Solution {
    public double minPrice(int[] prices, int[] discounts) {
        int[] p = prices.clone();
        int[] d = discounts.clone();
        Arrays.sort(p);
        Arrays.sort(d);
        long cents = 0; // 100 * the total, kept exact
        for (int x : p) {
            cents += 100L * x;
        }
        for (int i = 1; i <= Math.min(p.length, d.length); i++) {
            cents -= (long) p[p.length - i] * d[d.length - i]; // i-th largest price with i-th largest discount
        }
        return cents / 100.0;
    }
}
