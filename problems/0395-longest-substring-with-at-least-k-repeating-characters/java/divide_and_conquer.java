class Solution {
    public int longestSubstring(String s, int k) {
        return longest(s, 0, s.length(), k);
    }

    /** Longest valid substring inside s[lo..hi). */
    private int longest(String s, int lo, int hi, int k) {
        if (hi - lo < k) {
            return 0;
        }
        int[] count = new int[26];
        for (int i = lo; i < hi; i++) {
            count[s.charAt(i) - 'a']++;
        }
        int best = 0;
        int start = lo;
        boolean split = false;
        for (int i = lo; i < hi; i++) {
            if (count[s.charAt(i) - 'a'] < k) { // this letter cannot be part of any valid substring here
                best = Math.max(best, longest(s, start, i, k));
                start = i + 1;
                split = true;
            }
        }
        if (!split) {
            return hi - lo; // every letter present occurs at least k times
        }
        return Math.max(best, longest(s, start, hi, k));
    }
}
