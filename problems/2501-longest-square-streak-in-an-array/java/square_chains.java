class Solution {
    public int longestSquareStreak(int[] nums) {
        Set<Long> values = new HashSet<>();
        for (int x : nums) {
            values.add((long) x);
        }
        int best = -1;
        for (int x : nums) {
            int length = 1;
            for (long v = (long) x * x; values.contains(v); v = v * v) {
                length++; // the next square is also there
                if (v > 100000) {
                    break; // no number is bigger than 10^5, so the chain stops here
                }
            }
            if (length >= 2) {
                best = Math.max(best, length);
            }
        }
        return best;
    }
}
