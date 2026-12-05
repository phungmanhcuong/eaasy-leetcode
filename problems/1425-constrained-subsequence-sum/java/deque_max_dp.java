class Solution {
    public int constrainedSubsetSum(int[] nums, int k) {
        int n = nums.length;
        int[] best = new int[n]; // best[i]: best sum of a valid subsequence ending at i
        Deque<Integer> deque = new ArrayDeque<>(); // indexes in the window, best values decreasing
        int answer = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if (!deque.isEmpty() && deque.peekFirst() < i - k) {
                deque.pollFirst(); // too far back to jump from
            }
            int prev = deque.isEmpty() ? 0 : Math.max(0, best[deque.peekFirst()]); // start fresh if negative
            best[i] = nums[i] + prev;
            answer = Math.max(answer, best[i]);
            while (!deque.isEmpty() && best[deque.peekLast()] <= best[i]) {
                deque.pollLast(); // never the best again: i is newer and at least as good
            }
            deque.addLast(i);
        }
        return answer;
    }
}
