class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int n = text2.length();
        int[] prev = new int[n + 1]; // LCS of the processed prefix of text1 with every prefix of text2
        for (int i = 1; i <= text1.length(); i++) {
            int[] cur = new int[n + 1];
            for (int j = 1; j <= n; j++) {
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    cur[j] = prev[j - 1] + 1; // both last characters join the subsequence
                } else {
                    cur[j] = Math.max(prev[j], cur[j - 1]); // drop one of the two last characters
                }
            }
            prev = cur;
        }
        return prev[n];
    }
}
