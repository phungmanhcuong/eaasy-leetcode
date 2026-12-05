class Solution {
    public int maxProfit(int[] inventory, int orders) {
        final long mod = 1_000_000_007;
        long lo = 0;
        long hi = 1_000_000_000L; // find the highest price T such that selling everything above T is at most `orders`
        while (lo < hi) {
            long mid = (lo + hi + 1) / 2;
            long sold = 0;
            for (int x : inventory) {
                sold += Math.max(0, x - mid + 1); // balls sold at prices >= mid
            }
            if (sold >= orders) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        long price = lo; // we sell down to this price (partly)
        long total = 0;
        long sold = 0;
        for (int x : inventory) {
            if (x > price) { // sell this colour from x down to price + 1
                long count = x - price;
                total += (x + price + 1) * count / 2 % mod;
                sold += count;
            }
        }
        total += (orders - sold) % mod * price % mod; // the rest at exactly `price`
        return (int) (total % mod);
    }
}
