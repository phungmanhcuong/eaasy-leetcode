class Solution {
    public int maximumGood(int[][] statements) {
        int n = statements.length;
        int best = 0;
        for (int good = 0; good < (1 << n); good++) { // a guess of who is good
            if (Integer.bitCount(good) > best && consistent(statements, good)) {
                best = Integer.bitCount(good);
            }
        }
        return best;
    }

    private boolean consistent(int[][] st, int good) {
        int n = st.length;
        for (int i = 0; i < n; i++) {
            if ((good >> i & 1) == 0) {
                continue; // bad people may say anything
            }
            for (int j = 0; j < n; j++) {
                if (st[i][j] != 2 && st[i][j] != (good >> j & 1)) {
                    return false; // a good person never lies
                }
            }
        }
        return true;
    }
}
