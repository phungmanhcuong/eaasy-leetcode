class Solution {
    public boolean makesquare(int[] matchsticks) {
        int n = matchsticks.length;
        long total = 0;
        for (int x : matchsticks) {
            total += x;
        }
        if (n < 4 || total % 4 != 0) {
            return false;
        }
        long side = total / 4;
        // fill[mask]: length on the side currently being filled when exactly the sticks in mask are used
        // (-1: this set cannot be arranged into complete sides plus a partial one)
        long[] fill = new long[1 << n];
        Arrays.fill(fill, -1);
        fill[0] = 0;
        for (int mask = 0; mask < (1 << n); mask++) {
            if (fill[mask] < 0) {
                continue;
            }
            for (int i = 0; i < n; i++) {
                if ((mask >> i & 1) == 0 && fill[mask] + matchsticks[i] <= side) {
                    // a full side wraps around to 0: the next stick starts a new side
                    fill[mask | 1 << i] = (fill[mask] + matchsticks[i]) % side;
                }
            }
        }
        return fill[(1 << n) - 1] == 0;
    }
}
