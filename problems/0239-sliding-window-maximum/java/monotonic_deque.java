class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] res = new int[n - k + 1];
        Deque<Integer> deque = new ArrayDeque<>(); // indices of the window; their values fall from front to back
        for (int i = 0; i < n; i++) {
            if (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst(); // the front index has left the window
            }
            while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]) {
                deque.pollLast(); // smaller and older than nums[i]: can never be a maximum again
            }
            deque.addLast(i);
            if (i >= k - 1) {
                res[i - k + 1] = nums[deque.peekFirst()]; // the front holds the maximum of the window
            }
        }
        return res;
    }
}
