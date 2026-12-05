class Solution {
    public int countPartitions(int[] nums, int k) {
        final long mod = 1_000_000_007L;
        int n = nums.length;
        long[] ways = new long[n + 1]; // ways[i]: ways to split the first i numbers
        long[] pre = new long[n + 2]; // pre[i]: ways[0] + ... + ways[i-1]
        ways[0] = 1;
        pre[1] = 1;
        Deque<Integer> maxQ = new ArrayDeque<>(); // indexes, values going down
        Deque<Integer> minQ = new ArrayDeque<>(); // indexes, values going up
        int left = 0; // leftmost start of the last piece
        for (int i = 0; i < n; i++) {
            while (!maxQ.isEmpty() && nums[maxQ.peekLast()] <= nums[i]) {
                maxQ.pollLast();
            }
            maxQ.addLast(i);
            while (!minQ.isEmpty() && nums[minQ.peekLast()] >= nums[i]) {
                minQ.pollLast();
            }
            minQ.addLast(i);
            while (nums[maxQ.peekFirst()] - nums[minQ.peekFirst()] > k) { // the piece is too spread out
                left++;
                if (maxQ.peekFirst() < left) {
                    maxQ.pollFirst();
                }
                if (minQ.peekFirst() < left) {
                    minQ.pollFirst();
                }
            }
            ways[i + 1] = (pre[i + 1] - pre[left] + mod) % mod; // last piece starts at left .. i
            pre[i + 2] = (pre[i + 1] + ways[i + 1]) % mod;
        }
        return (int) ways[n];
    }
}
