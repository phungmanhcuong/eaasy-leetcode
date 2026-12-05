class Solution {
    public int maxDotProduct(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        int[][] best = new int[m + 1][n + 1]; // best[i][j]: best non-empty product using the first i and j
        for (int[] row : best) {
            Arrays.fill(row, Integer.MIN_VALUE / 2); // "no pair chosen yet" is not allowed as an answer
        }
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                int pair = nums1[i - 1] * nums2[j - 1];
                best[i][j] = Math.max(
                    Math.max(best[i - 1][j], best[i][j - 1]), // skip one of the two last numbers
                    pair + Math.max(0, best[i - 1][j - 1])); // pair them, adding the earlier best if it helps
            }
        }
        return best[m][n];
    }
}
