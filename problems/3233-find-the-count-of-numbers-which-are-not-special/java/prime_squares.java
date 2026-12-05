class Solution {
    public int nonSpecialCount(int l, int r) {
        int limit = (int) Math.sqrt(r) + 1;
        boolean[] composite = new boolean[limit + 1];
        int special = 0;
        for (int p = 2; p <= limit; p++) {
            if (composite[p]) {
                continue;
            }
            for (long q = (long) p * p; q <= limit; q += p) {
                composite[(int) q] = true;
            }
            long sq = (long) p * p; // the square of a prime has exactly 2 proper divisors: 1 and p
            if (sq >= l && sq <= r) {
                special++;
            }
        }
        return (r - l + 1) - special;
    }
}
