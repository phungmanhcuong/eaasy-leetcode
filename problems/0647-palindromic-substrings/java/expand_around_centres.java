class Solution {
    public int countSubstrings(String s) {
        int count = 0;
        for (int centre = 0; centre < s.length(); centre++) {
            count += expand(s, centre, centre); // odd length: one middle letter
            count += expand(s, centre, centre + 1); // even length: the middle is between two letters
        }
        return count;
    }

    /** Number of palindromes with this centre: each successful widening is one more. */
    private int expand(String s, int lo, int hi) {
        int found = 0;
        while (lo >= 0 && hi < s.length() && s.charAt(lo) == s.charAt(hi)) {
            found++;
            lo--;
            hi++;
        }
        return found;
    }
}
