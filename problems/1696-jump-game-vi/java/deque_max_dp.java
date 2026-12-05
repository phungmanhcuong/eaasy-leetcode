class Solution {
    public int maxResult(int[] nums, int k) {
        int n = nums.length;
        int[] best = new int[n]; // best[i]: highest score when standing on index i
        best[0] = nums[0];
        Deque<Integer> deque = new ArrayDeque<>(); // indexes in the window, best values decreasing
        deque.add(0);
        for (int i = 1; i < n; i++) {
            if (deque.peekFirst() < i - k) {
                deque.pollFirst(); // too far back to jump from
            }
            best[i] = nums[i] + best[deque.peekFirst()]; // jump from the best reachable index
            while (!deque.isEmpty() && best[deque.peekLast()] <= best[i]) {
                deque.pollLast(); // never the best again: i is newer and at least as good
            }
            deque.addLast(i);
        }
        return best[n - 1];
    }
}
