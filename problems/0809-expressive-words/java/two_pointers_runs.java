class Solution {
    public int expressiveWords(String s, String[] words) {
        int count = 0;
        for (String w : words) {
            if (stretchy(s, w)) {
                count++;
            }
        }
        return count;
    }

    private boolean stretchy(String s, String w) {
        int i = 0;
        int j = 0;
        while (i < s.length() && j < w.length()) {
            char c = s.charAt(i);
            if (w.charAt(j) != c) {
                return false;
            }
            int i2 = i;
            while (i2 < s.length() && s.charAt(i2) == c) {
                i2++; // the run of c in s
            }
            int j2 = j;
            while (j2 < w.length() && w.charAt(j2) == c) {
                j2++; // the run of c in the word
            }
            int big = i2 - i;
            int small = j2 - j;
            // equal runs are fine; otherwise the word's run must be shorter and s's run at least 3
            if (big != small && (big < small || big < 3)) {
                return false;
            }
            i = i2;
            j = j2;
        }
        return i == s.length() && j == w.length(); // both strings must be used up
    }
}
