class Solution {
    public int maxLength(int[] nums) {
        final long cap = 2520L * 10; // the largest possible lcm times the largest possible gcd
        int best = 0;
        for (int i = 0; i < nums.length; i++) {
            long prod = 1;
            long g = 0;
            long l = 1;
            for (int j = i; j < nums.length; j++) {
                prod *= nums[j];
                g = gcd(g, nums[j]);
                l = l / gcd(l, nums[j]) * nums[j];
                if (prod > cap) {
                    break; // the product only grows from here
                }
                if (prod == l * g) {
                    best = Math.max(best, j - i + 1);
                }
            }
        }
        return best;
    }

    private long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
