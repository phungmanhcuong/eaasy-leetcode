class Solution {
    public int shortestSubarray(int[] nums, int k) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        int best = n + 1;
        Deque<Integer> starts = new ArrayDeque<>(); // candidate start indices; their prefix sums increase
        for (int end = 0; end <= n; end++) {
            // a start that already works with this end can never do better with a later end: use it and drop it
            while (!starts.isEmpty() && prefix[end] - prefix[starts.peekFirst()] >= k) {
                best = Math.min(best, end - starts.pollFirst());
            }
            // a later start with a smaller-or-equal prefix sum beats the starts at the back
            while (!starts.isEmpty() && prefix[starts.peekLast()] >= prefix[end]) {
                starts.pollLast();
            }
            starts.addLast(end);
        }
        return best > n ? -1 : best;
    }
}
