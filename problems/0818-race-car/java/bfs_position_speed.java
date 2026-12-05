class Solution {
    public int racecar(int target) {
        Set<Long> seen = new HashSet<>();
        Deque<int[]> queue = new ArrayDeque<>(); // {position, speed}
        queue.add(new int[] {0, 1});
        seen.add(key(0, 1));
        for (int steps = 0; !queue.isEmpty(); steps++) {
            for (int i = queue.size(); i > 0; i--) {
                int[] cur = queue.poll();
                int pos = cur[0];
                int speed = cur[1];
                if (pos == target) {
                    return steps;
                }
                // A: move, then double the speed; positions far outside (0, 2 * target) are never useful
                int nextPos = pos + speed;
                if (nextPos > 0 && nextPos < 2 * target && seen.add(key(nextPos, speed * 2))) {
                    queue.add(new int[] {nextPos, speed * 2});
                }
                // R: stay, speed becomes -1 or +1
                int reversed = speed > 0 ? -1 : 1;
                if (seen.add(key(pos, reversed))) {
                    queue.add(new int[] {pos, reversed});
                }
            }
        }
        return -1;
    }

    private long key(int pos, int speed) {
        return ((long) pos << 32) ^ (speed & 0xffffffffL);
    }
}
