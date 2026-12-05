class Solution {
    public int minSideJumps(int[] obstacles) {
        final int none = Integer.MAX_VALUE / 2;
        int[] jumps = {1, 0, 1}; // the frog starts in lane 2 (index 1)
        for (int i = 1; i < obstacles.length; i++) {
            int blocked = obstacles[i] - 1; // -1 means no obstacle here
            if (blocked >= 0) {
                jumps[blocked] = none; // nobody can stand on a rock
            }
            int best = Math.min(jumps[0], Math.min(jumps[1], jumps[2]));
            for (int lane = 0; lane < 3; lane++) {
                if (lane != blocked) {
                    jumps[lane] = Math.min(jumps[lane], best + 1); // side jump from the best lane
                }
            }
        }
        return Math.min(jumps[0], Math.min(jumps[1], jumps[2]));
    }
}
