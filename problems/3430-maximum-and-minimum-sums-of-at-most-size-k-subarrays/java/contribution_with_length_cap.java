class Solution {
    public long minMaxSubarraySum(int[] nums, int k) {
        return total(nums, k, true) + total(nums, k, false);
    }

    /** Sum of the min (or max) over all subarrays of length at most k. */
    private long total(int[] nums, int k, boolean wantMin) {
        int n = nums.length;
        int[] left = new int[n]; // how many starts: i - left[i] + 1 choices
        int[] right = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && beats(nums[i], nums[stack.peek()], wantMin, false)) {
                stack.pop();
            }
            left[i] = stack.isEmpty() ? i + 1 : i - stack.peek(); // strict on the left
            stack.push(i);
        }
        stack.clear();
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && beats(nums[i], nums[stack.peek()], wantMin, true)) {
                stack.pop();
            }
            right[i] = stack.isEmpty() ? n - i : stack.peek() - i; // ties go to the left one
            stack.push(i);
        }
        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += nums[i] * count(left[i], right[i], k - 1);
        }
        return sum;
    }

    /** Should x pop y? On the left we pop on ties, on the right we do not. */
    private boolean beats(int x, int y, boolean wantMin, boolean strict) {
        if (wantMin) {
            return strict ? x < y : x <= y;
        }
        return strict ? x > y : x >= y;
    }

    /** Pairs (a, b) with 0 <= a < L, 0 <= b < R and a + b <= K. */
    private long count(long L, long R, long K) {
        long top = Math.min(L - 1, K); // largest a
        long full = Math.min(top, K - R + 1); // for a <= full, all R choices of b fit
        long res = 0;
        long s = 0;
        if (full >= 0) {
            res += (full + 1) * R;
            s = full + 1;
        }
        if (s <= top) { // here b can be 0 .. K - a
            long terms = top - s + 1;
            res += terms * (K + 1) - (s + top) * terms / 2;
        }
        return res;
    }
}
