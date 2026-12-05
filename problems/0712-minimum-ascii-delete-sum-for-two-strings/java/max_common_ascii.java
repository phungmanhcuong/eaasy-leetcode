class Solution {
    public int minimumDeleteSum(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        int[][] keep = new int[m + 1][n + 1]; // largest ASCII sum of a common subsequence of the prefixes
        int total = 0;
        for (char c : s1.toCharArray()) {
            total += c;
        }
        for (char c : s2.toCharArray()) {
            total += c;
        }
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    keep[i][j] = keep[i - 1][j - 1] + s1.charAt(i - 1);
                } else {
                    keep[i][j] = Math.max(keep[i - 1][j], keep[i][j - 1]);
                }
            }
        }
        return total - 2 * keep[m][n]; // a kept character survives in both strings
    }
}
