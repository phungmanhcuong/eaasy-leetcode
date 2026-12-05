class Solution {
    public int minimumBeautifulSubstrings(String s) {
        int n = s.length();
        int none = n + 1;
        int[] best = new int[n + 1]; // best[i]: fewest pieces for s[0..i-1]
        Arrays.fill(best, none);
        best[0] = 0;
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                if (best[j] < none && good(s.substring(j, i))) {
                    best[i] = Math.min(best[i], best[j] + 1); // last piece is s[j..i-1]
                }
            }
        }
        return best[n] == none ? -1 : best[n];
    }

    private boolean good(String piece) {
        if (piece.charAt(0) == '0') {
            return false; // no leading zero
        }
        long v = Long.parseLong(piece, 2);
        while (v % 5 == 0) {
            v /= 5;
        }
        return v == 1; // a power of 5
    }
}
