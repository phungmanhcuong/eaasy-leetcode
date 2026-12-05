class Solution {
    public int maximumSum(int[] arr) {
        int n = arr.length;
        int[] endingAt = new int[n]; // best subarray sum ending exactly at i
        int[] startingAt = new int[n]; // best subarray sum starting exactly at i
        endingAt[0] = arr[0];
        int best = arr[0];
        for (int i = 1; i < n; i++) {
            endingAt[i] = Math.max(endingAt[i - 1], 0) + arr[i];
            best = Math.max(best, endingAt[i]); // no deletion
        }
        startingAt[n - 1] = arr[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            startingAt[i] = Math.max(startingAt[i + 1], 0) + arr[i];
        }
        for (int i = 1; i + 1 < n; i++) {
            best = Math.max(best, endingAt[i - 1] + startingAt[i + 1]); // delete position i, join both sides
        }
        return best;
    }
}
