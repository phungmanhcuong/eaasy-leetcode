class Solution {
    public int countDifferentSubsequenceGCDs(int[] nums) {
        int max = 0;
        for (int x : nums) {
            max = Math.max(max, x);
        }
        boolean[] present = new boolean[max + 1];
        for (int x : nums) {
            present[x] = true;
        }
        int count = 0;
        for (int g = 1; g <= max; g++) {
            int gcdAll = 0; // GCD of every present multiple of g
            for (int m = g; m <= max && gcdAll != g; m += g) {
                if (present[m]) {
                    gcdAll = gcd(gcdAll, m);
                }
            }
            if (gcdAll == g) {
                count++; // the multiples of g together have GCD exactly g
            }
        }
        return count;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
