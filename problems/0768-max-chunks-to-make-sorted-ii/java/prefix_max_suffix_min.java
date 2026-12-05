class Solution {
    public int maxChunksToSorted(int[] arr) {
        int n = arr.length;
        int[] minRight = new int[n + 1]; // minRight[i]: smallest value in arr[i..]
        minRight[n] = Integer.MAX_VALUE;
        for (int i = n - 1; i >= 0; i--) {
            minRight[i] = Math.min(arr[i], minRight[i + 1]);
        }
        int chunks = 0;
        int maxLeft = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            maxLeft = Math.max(maxLeft, arr[i]);
            if (maxLeft <= minRight[i + 1]) {
                chunks++; // nothing on the left has to move past this point
            }
        }
        return chunks;
    }
}
