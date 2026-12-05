class Solution {
    public int numberOfCombinations(String num) {
        final int mod = 1_000_000_007;
        int n = num.length();
        int[][] lcp = new int[n + 1][n + 1]; // lcp[a][b]: common prefix length of num[a..] and num[b..]
        for (int a = n - 1; a >= 0; a--) {
            for (int b = n - 1; b >= 0; b--) {
                lcp[a][b] = num.charAt(a) == num.charAt(b) ? lcp[a + 1][b + 1] + 1 : 0;
            }
        }
        // sum[i][l]: splits of num[0..i) whose last number has length 1..l
        int[][] sum = new int[n + 1][n + 1];
        for (int i = 1; i <= n; i++) {
            for (int l = 1; l <= i; l++) {
                int j = i - l; // the last number is num[j..i)
                long ways = 0;
                if (num.charAt(j) != '0') {
                    if (j == 0) {
                        ways = 1; // the only number
                    } else {
                        ways = sum[j][Math.min(l - 1, j)]; // a shorter previous number is always smaller
                        if (j - l >= 0 && notBigger(num, lcp, j - l, j, l)) {
                            ways += sum[j][l] - sum[j][l - 1]; // an equal-length previous number that is not bigger
                        }
                    }
                }
                sum[i][l] = (int) (((sum[i][l - 1] + ways) % mod + mod) % mod);
            }
        }
        return sum[n][n];
    }

    /** Is num[a..a+l) <= num[b..b+l)? */
    private boolean notBigger(String num, int[][] lcp, int a, int b, int l) {
        int common = lcp[a][b];
        return common >= l || num.charAt(a + common) < num.charAt(b + common);
    }
}
