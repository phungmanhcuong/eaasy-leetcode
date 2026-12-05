class Solution {
    public int longestSubarray(int[] nums, int limit) {
        Deque<Integer> maxQ = new ArrayDeque<>(); // values in the window, decreasing: front is the maximum
        Deque<Integer> minQ = new ArrayDeque<>(); // values in the window, increasing: front is the minimum
        int left = 0;
        int best = 0;
        for (int right = 0; right < nums.length; right++) {
            int x = nums[right];
            while (!maxQ.isEmpty() && maxQ.peekLast() < x) {
                maxQ.pollLast();
            }
            maxQ.addLast(x);
            while (!minQ.isEmpty() && minQ.peekLast() > x) {
                minQ.pollLast();
            }
            minQ.addLast(x);
            while (maxQ.peekFirst() - minQ.peekFirst() > limit) { // too spread out: drop the leftmost value
                if (maxQ.peekFirst() == nums[left]) {
                    maxQ.pollFirst();
                }
                if (minQ.peekFirst() == nums[left]) {
                    minQ.pollFirst();
                }
                left++;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
