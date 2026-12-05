class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        int m = s1.length();
        int n = s2.length();
        if (m + n != s3.length()) {
            return false;
        }
        // ok[j]: the first i letters of s1 and the first j of s2 can form the first i + j letters of s3
        boolean[] ok = new boolean[n + 1];
        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                if (i == 0 && j == 0) {
                    ok[j] = true;
                    continue;
                }
                char want = s3.charAt(i + j - 1);
                boolean fromS1 = i > 0 && ok[j] && s1.charAt(i - 1) == want; // ok[j] still holds row i - 1
                boolean fromS2 = j > 0 && ok[j - 1] && s2.charAt(j - 1) == want;
                ok[j] = fromS1 || fromS2;
            }
        }
        return ok[n];
    }
}
