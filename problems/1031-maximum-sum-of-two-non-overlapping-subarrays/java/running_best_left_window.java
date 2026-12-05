class Solution {
    public int maxSumTwoNoOverlap(int[] nums, int firstLen, int secondLen) {
        int n = nums.length;
        int[] prefix = new int[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        return Math.max(best(prefix, firstLen, secondLen), best(prefix, secondLen, firstLen));
    }

    /** Best total with a window of length `left` entirely before a window of length `right`. */
    private int best(int[] prefix, int left, int right) {
        int bestLeft = 0; // best left window that ends at or before the start of the current right window
        int result = 0;
        for (int end = left + right; end < prefix.length; end++) {
            int rightStart = end - right;
            bestLeft = Math.max(bestLeft, prefix[rightStart] - prefix[rightStart - left]);
            result = Math.max(result, bestLeft + prefix[end] - prefix[rightStart]);
        }
        return result;
    }
}
