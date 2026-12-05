class Solution {
    public int[] maxSumOfThreeSubarrays(int[] nums, int k) {
        int n = nums.length;
        int count = n - k + 1; // number of windows
        long[] window = new long[count]; // window[i]: sum of nums[i .. i + k - 1]
        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += nums[i];
            if (i >= k) {
                sum -= nums[i - k];
            }
            if (i >= k - 1) {
                window[i - k + 1] = sum;
            }
        }
        int[] left = new int[count]; // left[i]: start of the best window among 0..i (the earliest on ties)
        for (int i = 1; i < count; i++) {
            left[i] = window[i] > window[left[i - 1]] ? i : left[i - 1];
        }
        int[] right = new int[count]; // right[i]: start of the best window among i..count-1 (the earliest on ties)
        right[count - 1] = count - 1;
        for (int i = count - 2; i >= 0; i--) {
            right[i] = window[i] >= window[right[i + 1]] ? i : right[i + 1];
        }
        int[] res = new int[3];
        long best = -1;
        for (int mid = k; mid + k < count; mid++) { // the middle window starts at mid
            int l = left[mid - k];
            int r = right[mid + k];
            long total = window[l] + window[mid] + window[r];
            if (total > best) { // strict: the first maximum has the smallest indices
                best = total;
                res = new int[] {l, mid, r};
            }
        }
        return res;
    }
}
