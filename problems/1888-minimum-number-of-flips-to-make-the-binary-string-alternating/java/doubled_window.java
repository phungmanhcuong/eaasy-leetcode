class Solution {
    public int minFlips(String s) {
        int n = s.length();
        String t = s + s; // every rotation is a window of length n in here
        int diff = 0; // mismatches against 0101... inside the window
        int best = Integer.MAX_VALUE;
        for (int i = 0; i < 2 * n; i++) {
            if (t.charAt(i) - '0' != i % 2) {
                diff++;
            }
            if (i >= n && t.charAt(i - n) - '0' != (i - n) % 2) {
                diff--; // that character left the window
            }
            if (i >= n - 1) {
                best = Math.min(best, Math.min(diff, n - diff)); // n - diff: against 1010...
            }
        }
        return best;
    }
}
