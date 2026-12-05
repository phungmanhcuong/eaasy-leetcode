class Solution {
    public long minIncrementOperations(int[] nums, int k) {
        // a, b, c: cheapest cost with the last raised number at i-3, i-2, i-1 (all earlier windows covered)
        long a = 0;
        long b = 0;
        long c = 0;
        for (int x : nums) {
            long here = Math.min(a, Math.min(b, c)) + Math.max(0, k - x); // raise x; the one before is close enough
            a = b;
            b = c;
            c = here;
        }
        return Math.min(a, Math.min(b, c)); // one of the last three must be raised
    }
}
