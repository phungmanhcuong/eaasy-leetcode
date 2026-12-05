class Solution {
    public int minElement(int[] nums) {
        int best = Integer.MAX_VALUE;
        for (int x : nums) {
            int s = 0;
            for (int v = x; v > 0; v /= 10) {
                s += v % 10;
            }
            best = Math.min(best, s);
        }
        return best;
    }
}
