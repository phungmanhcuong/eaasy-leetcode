class Solution {
    public int lenLongestFibSubseq(int[] arr) {
        int n = arr.length;
        Map<Integer, Integer> indexOf = new HashMap<>();
        for (int i = 0; i < n; i++) {
            indexOf.put(arr[i], i);
        }
        int[][] len = new int[n][n]; // len[j][k]: longest Fibonacci-like subsequence ending with arr[j], arr[k]
        int best = 0;
        for (int k = 0; k < n; k++) {
            for (int j = 0; j < k; j++) {
                Integer i = indexOf.get(arr[k] - arr[j]); // the element that must come before arr[j]
                if (i != null && i < j) {
                    len[j][k] = Math.max(len[i][j], 2) + 1; // extend the chain ending with (i, j), or start one of 3
                    best = Math.max(best, len[j][k]);
                }
            }
        }
        return best;
    }
}
