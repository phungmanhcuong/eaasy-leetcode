class Solution {
    public long maximumSumOfHeights(List<Integer> maxHeights) {
        int n = maxHeights.size();
        long[] left = new long[n]; // best total for towers 0..i going up to i, with tower i at full height
        long[] right = new long[n]; // the same for towers i..n-1 going down from i
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && maxHeights.get(stack.peek()) >= maxHeights.get(i)) {
                stack.pop(); // these get cut down to heights[i]
            }
            int j = stack.isEmpty() ? -1 : stack.peek(); // the last smaller limit
            left[i] = (j == -1 ? 0 : left[j]) + (long) maxHeights.get(i) * (i - j);
            stack.push(i);
        }
        stack.clear();
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && maxHeights.get(stack.peek()) >= maxHeights.get(i)) {
                stack.pop();
            }
            int j = stack.isEmpty() ? n : stack.peek();
            right[i] = (j == n ? 0 : right[j]) + (long) maxHeights.get(i) * (j - i);
            stack.push(i);
        }
        long best = 0;
        for (int i = 0; i < n; i++) {
            best = Math.max(best, left[i] + right[i] - maxHeights.get(i)); // the peak was counted twice
        }
        return best;
    }
}
