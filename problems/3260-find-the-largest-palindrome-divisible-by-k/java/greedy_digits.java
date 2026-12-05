class Solution {
    public String largestPalindrome(int n, int k) {
        int m = (n + 1) / 2; // digits we choose (the rest are mirrored)
        int[] pow = new int[n]; // 10^i mod k
        pow[0] = 1 % k;
        for (int i = 1; i < n; i++) {
            pow[i] = pow[i - 1] * 10 % k;
        }
        int[] weight = new int[m]; // what one unit of digit i adds, mod k
        for (int i = 0; i < m; i++) {
            int j = n - 1 - i; // its mirror position
            weight[i] = i == j ? pow[i] : (pow[i] + pow[j]) % k;
        }
        boolean[][] can = new boolean[m + 1][k]; // can[i][r]: digits i..m-1 can add up to r (mod k)
        can[m][0] = true;
        for (int i = m - 1; i >= 0; i--) {
            for (int r = 0; r < k; r++) {
                if (!can[i + 1][r]) {
                    continue;
                }
                for (int d = 0; d <= 9; d++) {
                    can[i][(r + d * weight[i]) % k] = true;
                }
            }
        }
        char[] res = new char[n];
        int sum = 0; // remainder of the digits chosen so far
        for (int i = 0; i < m; i++) {
            for (int d = 9; d >= 0; d--) { // the biggest digit that still allows a total of 0
                int after = (sum + d * weight[i]) % k;
                if (can[i + 1][(k - after) % k]) {
                    res[i] = (char) ('0' + d);
                    res[n - 1 - i] = res[i];
                    sum = after;
                    break;
                }
            }
        }
        return new String(res);
    }
}
