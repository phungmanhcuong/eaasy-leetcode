class Solution {
    public boolean isMatch(String s, String p) {
        int m = s.length();
        int n = p.length();
        // ok[j]: the text read so far matches the first j pattern characters (one row of the full table)
        boolean[] ok = new boolean[n + 1];
        ok[0] = true;
        for (int j = 1; j <= n && p.charAt(j - 1) == '*'; j++) {
            ok[j] = true; // leading stars match the empty text
        }
        for (int i = 1; i <= m; i++) {
            boolean diagonal = ok[0]; // the value of (i - 1, j - 1)
            ok[0] = false; // a non-empty text never matches the empty pattern
            for (int j = 1; j <= n; j++) {
                boolean above = ok[j]; // the value of (i - 1, j)
                char pc = p.charAt(j - 1);
                if (pc == '*') {
                    ok[j] = above || ok[j - 1]; // the star takes s[i-1], or the star is empty
                } else {
                    ok[j] = diagonal && (pc == '?' || pc == s.charAt(i - 1));
                }
                diagonal = above;
            }
        }
        return ok[n];
    }
}
