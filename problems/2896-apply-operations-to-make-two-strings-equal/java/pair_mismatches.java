class Solution {
    public int minOperations(String s1, String s2, int x) {
        List<Integer> diff = new ArrayList<>(); // positions where the strings differ
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                diff.add(i);
            }
        }
        int m = diff.size();
        if (m % 2 == 1) {
            return -1; // every operation fixes two positions
        }
        // costs are doubled so that "half of x" stays a whole number
        long[] best = new long[m + 1]; // best[i]: cheapest way to handle the first i positions
        for (int i = 1; i <= m; i++) {
            best[i] = best[i - 1] + x; // pair this one with some far position (x per pair = x/2 each)
            if (i >= 2) {
                long walk = 2L * (diff.get(i - 1) - diff.get(i - 2)); // flip neighbours step by step
                best[i] = Math.min(best[i], best[i - 2] + walk);
            }
        }
        return (int) (best[m] / 2);
    }
}
