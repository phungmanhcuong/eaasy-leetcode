class Solution {
    public long continuousSubarrays(int[] nums) {
        Deque<Integer> maxQ = new ArrayDeque<>(); // indexes, values falling from front to back
        Deque<Integer> minQ = new ArrayDeque<>(); // indexes, values rising from front to back
        long total = 0;
        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            while (!maxQ.isEmpty() && nums[maxQ.peekLast()] <= nums[right]) {
                maxQ.pollLast();
            }
            maxQ.addLast(right);
            while (!minQ.isEmpty() && nums[minQ.peekLast()] >= nums[right]) {
                minQ.pollLast();
            }
            minQ.addLast(right);
            while (nums[maxQ.peekFirst()] - nums[minQ.peekFirst()] > 2) { // shrink until the window is good
                left++;
                if (maxQ.peekFirst() < left) {
                    maxQ.pollFirst();
                }
                if (minQ.peekFirst() < left) {
                    minQ.pollFirst();
                }
            }
            total += right - left + 1; // every good subarray ending at right
        }
        return total;
    }
}
