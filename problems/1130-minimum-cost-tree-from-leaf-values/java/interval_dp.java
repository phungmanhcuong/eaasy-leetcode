class Solution {
    public int mctFromLeafValues(int[] arr) {
        int n = arr.length;
        int[][] largest = new int[n][n]; // largest leaf in arr[i..j]
        for (int i = 0; i < n; i++) {
            largest[i][i] = arr[i];
            for (int j = i + 1; j < n; j++) {
                largest[i][j] = Math.max(largest[i][j - 1], arr[j]);
            }
        }
        int[][] cost = new int[n][n]; // cost[i][j]: smallest sum of the non-leaf nodes of a tree over arr[i..j]
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len <= n; i++) {
                int j = i + len - 1;
                cost[i][j] = Integer.MAX_VALUE;
                for (int k = i; k < j; k++) { // left subtree arr[i..k], right subtree arr[k+1..j]
                    cost[i][j] = Math.min(cost[i][j], cost[i][k] + cost[k + 1][j] + largest[i][k] * largest[k + 1][j]);
                }
            }
        }
        return cost[0][n - 1];
    }
}
