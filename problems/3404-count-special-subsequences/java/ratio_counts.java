class Solution {
    public long numberOfSubsequences(int[] nums) {
        int n = nums.length;
        Map<Integer, Integer> pairs = new HashMap<>(); // reduced nums[p] / nums[q] -> how many (p, q)
        long count = 0;
        for (int r = 4; r < n - 2; r++) {
            int q = r - 2; // the newest q that leaves a gap before r
            for (int p = 0; p <= q - 2; p++) {
                pairs.merge(key(nums[p], nums[q]), 1, Integer::sum);
            }
            for (int s = r + 2; s < n; s++) {
                count += pairs.getOrDefault(key(nums[s], nums[r]), 0); // nums[s] / nums[r] must match
            }
        }
        return count;
    }

    private int key(int a, int b) { // the fraction a / b in lowest terms
        int g = gcd(a, b);
        return (a / g) * 1001 + b / g;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
