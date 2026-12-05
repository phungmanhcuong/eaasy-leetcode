class Solution {
    public int findMaxValueOfEquation(int[][] points, int k) {
        Deque<int[]> deque = new ArrayDeque<>(); // earlier points {x, y - x}, with y - x decreasing
        int best = Integer.MIN_VALUE;
        for (int[] p : points) {
            int x = p[0];
            int y = p[1];
            while (!deque.isEmpty() && x - deque.peekFirst()[0] > k) {
                deque.pollFirst(); // too far to the left to pair with this or any later point
            }
            if (!deque.isEmpty()) {
                best = Math.max(best, deque.peekFirst()[1] + y + x); // (y_i - x_i) + (y_j + x_j)
            }
            while (!deque.isEmpty() && deque.peekLast()[1] <= y - x) {
                deque.pollLast(); // never the best again: this point is newer and at least as good
            }
            deque.addLast(new int[] {x, y - x});
        }
        return best;
    }
}
