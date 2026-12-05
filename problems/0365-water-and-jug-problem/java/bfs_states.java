class Solution {
    public boolean canMeasureWater(int x, int y, int target) {
        Set<Long> seen = new HashSet<>();
        Deque<int[]> queue = new ArrayDeque<>();
        queue.add(new int[] {0, 0});
        seen.add(0L);
        while (!queue.isEmpty()) {
            int[] s = queue.poll();
            int a = s[0];
            int b = s[1];
            if (a == target || b == target || a + b == target) {
                return true;
            }
            int ab = Math.min(a, y - b); // amount that can be poured from jug 1 into jug 2
            int ba = Math.min(b, x - a); // and from jug 2 into jug 1
            int[][] next = {
                {x, b}, {a, y}, // fill one jug
                {0, b}, {a, 0}, // empty one jug
                {a - ab, b + ab}, {a + ba, b - ba} // pour one into the other
            };
            for (int[] t : next) {
                long key = (long) t[0] * (y + 1L) + t[1];
                if (seen.add(key)) {
                    queue.add(t);
                }
            }
        }
        return false;
    }
}
