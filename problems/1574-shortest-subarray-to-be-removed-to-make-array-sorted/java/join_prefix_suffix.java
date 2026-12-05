class Solution {
    public int findLengthOfShortestSubarray(int[] arr) {
        int n = arr.length;
        int right = n - 1;
        while (right > 0 && arr[right - 1] <= arr[right]) {
            right--; // arr[right..] is the longest sorted suffix
        }
        if (right == 0) {
            return 0; // already sorted
        }
        int best = right; // remove everything before the suffix
        for (int left = 0; left < n; left++) {
            if (left > 0 && arr[left] < arr[left - 1]) {
                break; // the prefix arr[0..left] is no longer sorted
            }
            while (right < n && arr[right] < arr[left]) {
                right++; // the suffix must start at a value >= arr[left]
            }
            best = Math.min(best, right - left - 1); // remove arr[left+1 .. right-1]
        }
        return best;
    }
}
