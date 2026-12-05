class Solution {
    private static final int MOD = 1_000_000_007;
    private int[][] nextAt; // nextAt[i][c]: first index >= i holding letter c (n if none)
    private int[][] prevAt; // prevAt[i][c]: last index <= i holding letter c (-1 if none)
    private int[][] memo;
    private int n;

    public int countPalindromicSubsequences(String s) {
        n = s.length();
        nextAt = new int[n + 1][4];
        prevAt = new int[n][4];
        Arrays.fill(nextAt[n], n);
        for (int i = n - 1; i >= 0; i--) {
            nextAt[i] = nextAt[i + 1].clone();
            nextAt[i][s.charAt(i) - 'a'] = i;
        }
        for (int i = 0; i < n; i++) {
            prevAt[i] = i > 0 ? prevAt[i - 1].clone() : new int[] {-1, -1, -1, -1};
            prevAt[i][s.charAt(i) - 'a'] = i;
        }
        memo = new int[n][n];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }
        return count(0, n - 1);
    }

    /** Distinct non-empty palindromic subsequences of s[i..j]. */
    private int count(int i, int j) {
        if (i > j) {
            return 0;
        }
        if (memo[i][j] >= 0) {
            return memo[i][j];
        }
        long total = 0;
        for (int c = 0; c < 4; c++) { // palindromes that start and end with letter c
            int lo = nextAt[i][c];
            int hi = prevAt[j][c];
            if (lo > j || hi < i) {
                continue; // the letter does not occur
            }
            total += 1; // "c"
            if (lo < hi) {
                total += 1 + count(lo + 1, hi - 1); // "cc" and "c X c": the outermost pair loses nothing
            }
        }
        memo[i][j] = (int) (total % MOD);
        return memo[i][j];
    }
}
