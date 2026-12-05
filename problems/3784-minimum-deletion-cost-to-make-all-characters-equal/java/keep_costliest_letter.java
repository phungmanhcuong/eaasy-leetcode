class Solution {
    public long minCost(String s, int[] cost) {
        long[] byLetter = new long[26];
        long total = 0;
        for (int i = 0; i < cost.length; i++) {
            byLetter[s.charAt(i) - 'a'] += cost[i];
            total += cost[i];
        }
        long keep = 0;
        for (long v : byLetter) {
            keep = Math.max(keep, v); // the letter that would cost most to delete stays
        }
        return total - keep;
    }
}
