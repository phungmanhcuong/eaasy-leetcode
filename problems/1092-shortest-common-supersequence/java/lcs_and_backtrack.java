class Solution {
    public String shortestCommonSupersequence(String str1, String str2) {
        int m = str1.length();
        int n = str2.length();
        int[][] lcs = new int[m + 1][n + 1]; // lcs[i][j]: LCS length of the first i and first j characters
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (str1.charAt(i - 1) == str2.charAt(j - 1)) {
                    lcs[i][j] = lcs[i - 1][j - 1] + 1;
                } else {
                    lcs[i][j] = Math.max(lcs[i - 1][j], lcs[i][j - 1]);
                }
            }
        }
        StringBuilder sb = new StringBuilder(); // built from the end
        int i = m;
        int j = n;
        while (i > 0 && j > 0) {
            if (str1.charAt(i - 1) == str2.charAt(j - 1)) {
                sb.append(str1.charAt(i - 1)); // shared: written once for both strings
                i--;
                j--;
            } else if (lcs[i - 1][j] >= lcs[i][j - 1]) {
                sb.append(str1.charAt(--i)); // dropping this character of str1 keeps the LCS
            } else {
                sb.append(str2.charAt(--j));
            }
        }
        while (i > 0) {
            sb.append(str1.charAt(--i));
        }
        while (j > 0) {
            sb.append(str2.charAt(--j));
        }
        return sb.reverse().toString();
    }
}
