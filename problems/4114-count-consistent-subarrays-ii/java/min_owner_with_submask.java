class Solution {
    public long countConsistent(int[] nums) {
        int n = nums.length;
        final int BITS = 20;
        int[] left = new int[n]; // the subarray may start after this index
        int[] right = new int[n]; // ... and end before this index
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < n; i++) { // previous value <= nums[i] (so the leftmost minimum owns the subarray)
            while (!stack.isEmpty() && nums[stack.peek()] > nums[i]) {
                stack.pop();
            }
            left[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }
        stack.clear();
        for (int i = n - 1; i >= 0; i--) { // next value < nums[i]
            while (!stack.isEmpty() && nums[stack.peek()] >= nums[i]) {
                stack.pop();
            }
            right[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }
        int[] lastMissing = new int[BITS]; // last index so far whose value lacks bit b
        Arrays.fill(lastMissing, -1);
        for (int i = 0; i < n; i++) {
            for (int b = 0; b < BITS; b++) {
                if ((nums[i] >> b & 1) == 1) {
                    left[i] = Math.max(left[i], lastMissing[b]); // that element would break the AND
                }
            }
            for (int b = 0; b < BITS; b++) {
                if ((nums[i] >> b & 1) == 0) {
                    lastMissing[b] = i;
                }
            }
        }
        int[] nextMissing = new int[BITS];
        Arrays.fill(nextMissing, n);
        long total = 0;
        for (int i = n - 1; i >= 0; i--) {
            for (int b = 0; b < BITS; b++) {
                if ((nums[i] >> b & 1) == 1) {
                    right[i] = Math.min(right[i], nextMissing[b]);
                }
            }
            for (int b = 0; b < BITS; b++) {
                if ((nums[i] >> b & 1) == 0) {
                    nextMissing[b] = i;
                }
            }
            total += (long) (i - left[i]) * (right[i] - i); // starts times ends
        }
        return total;
    }
}
