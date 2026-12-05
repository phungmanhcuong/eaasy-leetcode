class Solution {
    public int minimumOperations(int[] nums, int start, int goal) {
        boolean[] seen = new boolean[1001];
        seen[start] = true;
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(start);
        for (int steps = 1; !queue.isEmpty(); steps++) {
            for (int size = queue.size(); size > 0; size--) {
                int x = queue.poll();
                for (int n : nums) {
                    for (int y : new int[] {x + n, x - n, x ^ n}) {
                        if (y == goal) {
                            return steps; // reaching goal counts even outside 0..1000
                        }
                        if (y >= 0 && y <= 1000 && !seen[y]) {
                            seen[y] = true; // outside the range no more operations are allowed
                            queue.add(y);
                        }
                    }
                }
            }
        }
        return -1;
    }
}
