class Solution {
    public int stoneGameV(int[] stoneValue) {
        int n = stoneValue.length;
        int[] prefix = new int[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + stoneValue[i];
        }
        int[][] best = new int[n][n]; // best[i][j]: Alice's best score from stones i..j
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;
                int value = 0;
                for (int k = i; k < j; k++) { // split into i..k and k+1..j
                    int left = prefix[k + 1] - prefix[i];
                    int right = prefix[j + 1] - prefix[k + 1];
                    if (left < right) {
                        value = Math.max(value, left + best[i][k]); // Bob throws away the heavier right part
                    } else if (left > right) {
                        value = Math.max(value, right + best[k + 1][j]);
                    } else { // a tie: Alice chooses which part to keep
                        value = Math.max(value, left + Math.max(best[i][k], best[k + 1][j]));
                    }
                }
                best[i][j] = value;
            }
        }
        return best[0][n - 1];
    }
}
