class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int[] left = new int[n]; // index of the nearest strictly lower bar on the left, or -1
        int[] right = new int[n]; // index of the nearest strictly lower bar on the right, or n
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]) {
                stack.pop();
            }
            left[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }
        stack.clear();
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]) {
                stack.pop();
            }
            right[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }
        int best = 0;
        for (int i = 0; i < n; i++) {
            best = Math.max(best, heights[i] * (right[i] - left[i] - 1)); // bar i as the lowest bar
        }
        return best;
    }
}
