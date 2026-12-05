class Solution {
    public int[] canSeePersonsCount(int[] heights) {
        int n = heights.length;
        int[] res = new int[n];
        Deque<Integer> stack = new ArrayDeque<>(); // heights to the right that are not hidden, growing downward
        for (int i = n - 1; i >= 0; i--) {
            int seen = 0;
            while (!stack.isEmpty() && stack.peek() < heights[i]) {
                stack.pop(); // a shorter person: visible, and hidden from everyone further left
                seen++;
            }
            if (!stack.isEmpty()) {
                seen++; // the first taller person is visible too (and blocks the rest)
            }
            res[i] = seen;
            stack.push(heights[i]);
        }
        return res;
    }
}
