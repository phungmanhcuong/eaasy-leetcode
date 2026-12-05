class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[2 * n + 1]; // prefix sums of nums written twice
        for (int i = 0; i < 2 * n; i++) {
            prefix[i + 1] = prefix[i] + nums[i % n];
        }
        long best = Long.MIN_VALUE;
        Deque<Integer> window = new ArrayDeque<>(); // candidate starts, their prefix sums increasing
        window.add(0);
        for (int j = 1; j <= 2 * n; j++) {
            if (window.peekFirst() < j - n) {
                window.pollFirst(); // a subarray may have at most n elements
            }
            best = Math.max(best, prefix[j] - prefix[window.peekFirst()]); // the smallest prefix in the window
            while (!window.isEmpty() && prefix[window.peekLast()] >= prefix[j]) {
                window.pollLast();
            }
            window.addLast(j);
        }
        return (int) best;
    }
}
