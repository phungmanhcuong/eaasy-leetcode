class Solution {
    public long countSubarrays(int[] nums, long k) {
        Deque<Integer> maxQ = new ArrayDeque<>(); // indices, values decreasing
        Deque<Integer> minQ = new ArrayDeque<>(); // indices, values increasing
        long count = 0;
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
            while ((long) (nums[maxQ.peekFirst()] - nums[minQ.peekFirst()]) * (right - left + 1) > k) {
                left++; // too costly: shrink from the left
                if (maxQ.peekFirst() < left) {
                    maxQ.pollFirst();
                }
                if (minQ.peekFirst() < left) {
                    minQ.pollFirst();
                }
            }
            count += right - left + 1; // every left end from left to right works
        }
        return count;
    }
}
