class Solution {
    public long interchangeableRectangles(int[][] rectangles) {
        Map<Long, Long> seen = new HashMap<>(); // reduced ratio -> rectangles so far with it
        long pairs = 0;
        for (int[] r : rectangles) {
            int g = gcd(r[0], r[1]);
            long key = (long) (r[0] / g) * 1_000_000_007L + r[1] / g; // exact: no floating point
            long before = seen.getOrDefault(key, 0L);
            pairs += before; // pairs with every earlier rectangle of the same shape
            seen.put(key, before + 1);
        }
        return pairs;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
