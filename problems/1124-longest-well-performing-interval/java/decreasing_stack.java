class Solution {
    public int longestWPI(int[] hours) {
        int n = hours.length;
        int[] prefix = new int[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + (hours[i] > 8 ? 1 : -1);
        }
        Deque<Integer> stack = new ArrayDeque<>(); // indices with strictly decreasing prefix values
        for (int i = 0; i <= n; i++) {
            if (stack.isEmpty() || prefix[i] < prefix[stack.peek()]) {
                stack.push(i); // only a new minimum can be a better left end
            }
        }
        int best = 0;
        for (int j = n; j >= 0; j--) {
            while (!stack.isEmpty() && prefix[stack.peek()] < prefix[j]) {
                best = Math.max(best, j - stack.pop()); // j is the farthest right end for this left end
            }
        }
        return best;
    }
}
