class Solution {
    public int minOperations(int[] nums) {
        int n = nums.length;
        int ones = 0;
        for (int x : nums) {
            if (x == 1) {
                ones++;
            }
        }
        if (ones > 0) {
            return n - ones; // each other number takes one step next to a 1
        }
        int shortest = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            int g = 0;
            for (int j = i; j < n; j++) {
                g = gcd(g, nums[j]);
                if (g == 1) {
                    shortest = Math.min(shortest, j - i + 1);
                    break;
                }
            }
        }
        if (shortest == Integer.MAX_VALUE) {
            return -1; // the gcd of everything is above 1: 1 can never appear
        }
        return (shortest - 1) + (n - 1); // make one 1, then turn the rest into 1s
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
